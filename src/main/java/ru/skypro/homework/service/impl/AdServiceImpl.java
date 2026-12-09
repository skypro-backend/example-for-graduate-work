package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.entity.AdEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;
import ru.skypro.homework.service.FileService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
/**
 * Реализация сервиса для работы с объявлениями.
 * Использует репозиторий для доступа к БД, маппер для преобразования данных
 * и файловый сервис для работы с картинками.
 */
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;
    private final FileService fileService;

    @Override
    public Ads getAllAds() {
        List<Ad> ads = adRepository.findAll().stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());

        Ads response = new Ads();
        response.setCount(ads.size());
        response.setResults(ads);
        return response;
    }

    @Override
    public Ad addAd(String email, CreateOrUpdateAd createAd, MultipartFile image) throws IOException {
        UserEntity author = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Автор не найден"));

        AdEntity adEntity = adMapper.toEntity(createAd);
        adEntity.setAuthor(author);

        if (image != null && !image.isEmpty()) {
            String fileName = fileService.saveImage(image);
            adEntity.setImage(fileName);
        } else {
            adEntity.setImage("default.jpg");
        }

        AdEntity saved = adRepository.save(adEntity);
        return adMapper.toDto(saved);
    }

    @Override
    public Ads getAdsMe(String email) {
        UserEntity author = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        List<Ad> ads = adRepository.findAllByAuthorId(author.getId()).stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());

        Ads response = new Ads();
        response.setCount(ads.size());
        response.setResults(ads);
        return response;
    }

    @Override
    public ExtendedAd getAds(Integer id) {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Объявление не найдено"));
        return adMapper.toExtendedDto(ad);
    }

    @Override
    public Ad updateAds(Integer id, CreateOrUpdateAd updateAd) {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Объявление не найдено"));

        checkAccess(ad.getAuthor().getEmail());

        ad.setTitle(updateAd.getTitle());
        ad.setPrice(updateAd.getPrice());
        ad.setDescription(updateAd.getDescription());
        return adMapper.toDto(adRepository.save(ad));
    }

    @Override
    public void removeAd(Integer id) {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Объявление не найдено"));

        checkAccess(ad.getAuthor().getEmail());

        adRepository.deleteById(id);
    }

    @Override
    public void updateImage(Integer id, MultipartFile image) throws IOException {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Объявление не найдено"));
        checkAccess(ad.getAuthor().getEmail());
        if (image != null && !image.isEmpty()) {
            String fileName = fileService.saveImage(image);
            ad.setImage(fileName);
            adRepository.save(ad);
        }
    }

    @Override
    public byte[] getAdImage(Integer id) throws IOException {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Объявление не найдено"));
        return fileService.getImage(ad.getImage());
    }

    private void checkAccess(String ownerEmail) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null) {
            throw new AccessDeniedException("Пользователь не авторизован");
        }

        String currentUsername = auth.getName(); // email текущего пользователя

        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!ownerEmail.equals(currentUsername) && !isAdmin) {
            throw new AccessDeniedException("У вас нет прав на изменение этого ресурса");
        }
    }
}