package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.entity.AdEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;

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
                .orElseThrow(() -> new RuntimeException("Автор не найден"));

        AdEntity adEntity = adMapper.toEntity(createAd);
        adEntity.setAuthor(author);
        // adEntity.setImage(...); // Заглушка для картинки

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
                .orElseThrow(() -> new RuntimeException("Объявление не найдено"));
        return adMapper.toExtendedDto(ad);
    }

    @Override
    public Ad updateAds(Integer id, CreateOrUpdateAd updateAd) {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Объявление не найдено"));

        ad.setTitle(updateAd.getTitle());
        ad.setPrice(updateAd.getPrice());
        ad.setDescription(updateAd.getDescription());

        AdEntity saved = adRepository.save(ad);
        return adMapper.toDto(saved);
    }

    @Override
    public void removeAd(Integer id) {
        adRepository.deleteById(id);
    }

    @Override
    public void updateImage(Integer id, MultipartFile image) throws IOException {
    }
}