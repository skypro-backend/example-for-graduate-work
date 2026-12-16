package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;
import ru.skypro.homework.entity.Ad;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
/** Реализация сервиса объявлений с проверкой прав владения. */
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;

    @Override
    /**
     * Возвращает список всех объявлений.
     *
     * @return DTO со списком объявлений и их количеством
     */
    public AdsDTO getAllAds() {
        List<AdDTO> results = adRepository.findAll().stream()
                .map(adMapper::toDTO)
                .collect(Collectors.toList());
        return new AdsDTO(results.size(), results);
    }

    @Override
    /**
     * Создаёт новое объявление от имени указанного автора.
     *
     * @param properties данные объявления (title, price, description)
     * @param image      байты картинки объявления
     * @param username   логин автора
     * @return созданное объявление
     */
    public AdDTO createAd(CreateOrUpdateAdDTO properties, byte[] image, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Author not found"));
        Ad ad = Ad.builder()
                .title(properties.getTitle())
                .description(properties.getDescription())
                .price(properties.getPrice())
                .author(author)
                .image(image)
                .build();
        return adMapper.toDTO(adRepository.save(ad));
    }

    @Override
    /**
     * Возвращает объявление по идентификатору с данными автора.
     *
     * @param id идентификатор объявления
     * @return расширенное представление объявления
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    public ExtendedAdDTO getAdById(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        return adMapper.toExtendedDTO(ad);
    }

    @Override
    /**
     * Обновляет объявление. Разрешено только автору или администратору.
     *
     * @param id         идентификатор объявления
     * @param properties новые данные
     * @param username   логин текущего пользователя
     * @param isAdmin    флаг роли ADMIN
     * @return обновлённое объявление
     */
    public AdDTO updateAd(Integer id, CreateOrUpdateAdDTO properties, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        ad.setTitle(properties.getTitle());
        ad.setDescription(properties.getDescription());
        ad.setPrice(properties.getPrice());
        return adMapper.toDTO(adRepository.save(ad));
    }

    @Override
    /**
     * Удаляет объявление. Разрешено только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param username логин текущего пользователя
     * @param isAdmin  флаг роли ADMIN
     */
    public void deleteAd(Integer id, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        adRepository.delete(ad);
    }

    @Override
    /**
     * Возвращает объявления указанного автора.
     *
     * @param username логин пользователя
     * @return список объявлений автора
     */
    public AdsDTO getMyAds(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        List<AdDTO> results = adRepository.findByAuthorId(user.getId()).stream()
                .map(adMapper::toDTO)
                .collect(Collectors.toList());
        return new AdsDTO(results.size(), results);
    }

    // === Этап IV ===
    @Override
    /**
     * Возвращает байты картинки объявления.
     *
     * @param id идентификатор объявления
     * @return байты картинки или {@code null}, если не задана
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    public byte[] getImage(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        return ad.getImage();
    }

    @Override
    /**
     * Обновляет картинку объявления. Разрешено только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param image    загружаемый файл-картинка
     * @param username логин текущего пользователя
     * @param isAdmin  флаг роли ADMIN
     */
    public void updateImage(Integer id, MultipartFile image, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        ad.setImage(toBytes(image));
        adRepository.save(ad);
    }

    private byte[] toBytes(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Image is empty");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only image files are allowed");
        }
        try {
            return file.getBytes();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read image", e);
        }
    }

    private void checkOwnership(Ad ad, String username, boolean isAdmin) {
        if (!isAdmin && !ad.getAuthor().getUsername().equals(username)) {
            throw new AccessDeniedException("Not authorized to modify this ad");
        }
    }
}