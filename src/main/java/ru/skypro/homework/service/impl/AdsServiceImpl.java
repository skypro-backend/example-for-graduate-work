package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.entity.AdsEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.AdsMapper;
import ru.skypro.homework.repository.AdsRepository;
import ru.skypro.homework.service.AdsService;
import ru.skypro.homework.service.FileService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с объявлениями.
 * Использует AdsRepository для доступа к БД, AdsMapper для маппинга и FileService для картинок.
 */
@Service
@RequiredArgsConstructor
public class AdsServiceImpl implements AdsService {

    private final AdsRepository adsRepository;
    private final AdsMapper adsMapper;
    private final SecurityUtils securityUtils;
    private final FileService fileService;

    /**
     * {@inheritDoc}
     */
    @Override
    public Ads getAllAds() {
        List<Ad> ads = adsRepository.findAll().stream()
                .map(adsMapper::toDto)
                .collect(Collectors.toList());

        Ads result = new Ads();
        result.setCount(ads.size());
        result.setResults(ads);
        return result;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Ad addAd(CreateOrUpdateAd createAd, MultipartFile image) {
        AdsEntity entity = adsMapper.toEntity(createAd);
        entity.setAuthor(securityUtils.getCurrentUser());

        if (image != null && !image.isEmpty()) {
            String imageUrl = fileService.uploadImage(image, "ads");
            entity.setImage(imageUrl);
        }

        AdsEntity saved = adsRepository.save(entity);
        return adsMapper.toDto(saved);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExtendedAd getAds(Integer id) {
        AdsEntity entity = adsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Объявление не найдено"));
        return adsMapper.toExtendedDto(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void removeAd(Integer id) {
        AdsEntity entity = adsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Объявление не найдено"));

        UserEntity currentUser = securityUtils.getCurrentUser();
        if (!entity.getAuthor().getId().equals(currentUser.getId())
                && currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("У вас нет прав на удаление этого объявления");
        }

        adsRepository.delete(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Ad updateAds(Integer id, CreateOrUpdateAd updateAd) {
        AdsEntity entity = adsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Объявление не найдено"));

        UserEntity currentUser = securityUtils.getCurrentUser();
        if (!entity.getAuthor().getId().equals(currentUser.getId())
                && currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("У вас нет прав на редактирование этого объявления");
        }

        adsMapper.updateEntityFromDto(updateAd, entity);
        AdsEntity saved = adsRepository.save(entity);
        return adsMapper.toDto(saved);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Ads getAdsMe() {
        UserEntity currentUser = securityUtils.getCurrentUser();
        List<Ad> ads = adsRepository.findAllByAuthorId(currentUser.getId()).stream()
                .map(adsMapper::toDto)
                .collect(Collectors.toList());

        Ads result = new Ads();
        result.setCount(ads.size());
        result.setResults(ads);
        return result;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public byte[] updateImage(Integer id, MultipartFile image) {
        AdsEntity entity = adsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Объявление не найдено"));

        UserEntity currentUser = securityUtils.getCurrentUser();
        if (!entity.getAuthor().getId().equals(currentUser.getId())
                && currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("У вас нет прав на изменение картинки");
        }

        if (image != null && !image.isEmpty()) {
            byte[] bytes;
            try {
                bytes = image.getBytes();
            } catch (IOException e) {
                throw new RuntimeException("Ошибка чтения файла", e);
            }

            String imageUrl = fileService.uploadImage(image, "ads");
            entity.setImage(imageUrl);
            adsRepository.save(entity);

            return bytes;
        }
        return new byte[0];
    }
}