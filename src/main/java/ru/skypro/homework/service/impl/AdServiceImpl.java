package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.exception.AdNotFoundException;
import ru.skypro.homework.exception.UserNotFoundException;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.util.ImageUtils;

import org.springframework.security.access.AccessDeniedException;

import java.util.List;
import java.util.Optional;

/**
 * Реализация сервиса управления объявлениями.
 * Реализует CRUD-операции с проверкой прав доступа (автор или ADMIN).
 */
@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    /** JPA-репозиторий объявлений */
    private final AdRepository adRepository;
    /** JPA-репозиторий пользователей */
    private final UserRepository userRepository;
    /** Маппер для преобразования между DTO и Entity */
    private final AdMapper adMapper;
    /** Сервис управления изображениями */
    private final ImageService imageService;

    /**
     * Получение всех объявлений с пагинацией.
     * @param pageable параметры пагинации
     * @return список всех объявлений
     */
    @Override
    @Transactional(readOnly = true)
    public Ads getAllAds(Pageable pageable) {
        Page<AdModel> page = adRepository.findAll(pageable);
        return wrapAds(page.getContent(), page.getTotalElements());
    }

    /**
     * Создание нового объявления.
     * Сохраняет изображение в ФС и ссылку в БД.
     */
    @Override
    @Transactional
    public Ad addAd(CreateOrUpdateAd properties, MultipartFile image, String username) {
        UserModel author = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));
        AdModel adEntity = adMapper.toAdEntity(properties, author);
        // Сохраняем изображение и получаем имя файла
        String filename = imageService.saveImage(image);
        adEntity.setImage(filename);
        adRepository.save(adEntity);
        return adMapper.toAdDTO(adEntity);
    }

    /**
     * Получение объявлений текущего пользователя.
     */
    @Override
    @Transactional(readOnly = true)
    public Ads getAdsMe(String username) {
        UserModel author = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));
        List<AdModel> ads = adRepository.findByAuthor(author);
        return wrapAds(ads, ads.size());
    }

    /**
     * Получение объявления по ID.
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<ExtendedAd> getAdById(Integer id) {
        return adRepository.findById(id)
                .map(adMapper::toExtendedAdDTO);
    }

    /**
     * Обновление объявления с проверкой прав.
     * Доступно только автору или пользователю с ролью ADMIN.
     */
    @Override
    @Transactional
    public Optional<Ad> updateAd(Integer id, CreateOrUpdateAd properties, String username) {
        return adRepository.findById(id)
                .filter(ad -> isAdAuthorOrAdmin(ad, username))
                .map(ad -> {
                    adMapper.updateAdFromDTO(ad, properties);
                    adRepository.save(ad);
                    return adMapper.toAdDTO(ad);
                });
    }

    /**
     * Удаление объявления с проверкой прав.
     * Доступно только автору или пользователю с ролью ADMIN.
     */
    @Override
    @Transactional
    public void removeAd(Integer id, String username) {
        AdModel ad = adRepository.findById(id)
                .orElseThrow(() -> new AdNotFoundException(ErrorMessages.AD_NOT_FOUND));
        if (!isAdAuthorOrAdmin(ad, username)) {
            throw new AccessDeniedException(ErrorMessages.ACCESS_DENIED);
        }
        adRepository.delete(ad);
    }

    /**
     * Обновление изображения объявления с проверкой прав.
     */
    @Override
    @Transactional
    public void updateImage(Integer id, MultipartFile image, String username) {
        AdModel ad = adRepository.findById(id)
                .orElseThrow(() -> new AdNotFoundException(ErrorMessages.AD_NOT_FOUND));
        if (!isAdAuthorOrAdmin(ad, username)) {
            throw new AccessDeniedException(ErrorMessages.ACCESS_DENIED);
        }
        // Удаляем старое изображение
        if (ad.getImage() != null) {
            imageService.deleteImage(ad.getImage());
        }
        // Сохраняем новое
        String filename = imageService.saveImage(image);
        ad.setImage(filename);
        adRepository.save(ad);
    }

    /**
     * Обёртывает список объявлений в объект Ads с подсчётом.
     */
    private Ads wrapAds(List<AdModel> ads, long total) {
        Ads result = new Ads();
        result.setCount((int) total);
        result.setResults(ads.stream()
                .map(adMapper::toAdDTO)
                .collect(java.util.stream.Collectors.toList()));
        return result;
    }

    /**
     * Проверяет, является ли пользователь автором объявления или имеет роль ADMIN.
     * @param ad объявление
     * @param username имя пользователя
     * @return true если пользователь может управлять объявлением
     */
    private boolean isAdAuthorOrAdmin(AdModel ad, String username) {
        // Если пользователь не автор, проверяем роль ADMIN
        if (ad.getAuthor() == null || !ad.getAuthor().getUsername().equals(username)) {
            return userRepository.findByUsername(username)
                    .map(user -> user.getRole() == Role.ADMIN)
                    .orElse(false);
        }
        return true;
    }
}
