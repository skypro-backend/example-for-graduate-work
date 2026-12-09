package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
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

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;
    private final ImageService imageService;

    @Override
    @Transactional(readOnly = true)
    public Ads getAllAds() {
        List<AdModel> ads = adRepository.findAll();
        return wrapAds(ads, ads.size());
    }

    @Override
    @Transactional
    public Ad addAd(CreateOrUpdateAd properties, MultipartFile image, String username) {
        UserModel author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.USER_NOT_FOUND));
        AdModel adEntity = adMapper.toAdEntity(properties, author);
        String filename = imageService.saveImage(image);
        adEntity.setImage(filename);
        adRepository.save(adEntity);
        return adMapper.toAdDTO(adEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Ads getAdsMe(String username) {
        UserModel author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.USER_NOT_FOUND));
        List<AdModel> ads = adRepository.findByAuthor(author);
        return wrapAds(ads, ads.size());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ExtendedAd> getAdById(Integer id) {
        return adRepository.findById(id)
                .map(adMapper::toExtendedAdDTO);
    }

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

    @Override
    @Transactional
    public void removeAd(Integer id, String username) {
        AdModel ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.AD_NOT_FOUND));
        if (!isAdAuthorOrAdmin(ad, username)) {
            throw new AccessDeniedException(ErrorMessages.ACCESS_DENIED);
        }
        adRepository.delete(ad);
    }

    @Override
    @Transactional
    public void updateImage(Integer id, MultipartFile image, String username) {
        AdModel ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.AD_NOT_FOUND));
        if (!isAdAuthorOrAdmin(ad, username)) {
            throw new AccessDeniedException(ErrorMessages.ACCESS_DENIED);
        }
        if (ad.getImage() != null) {
            imageService.deleteImage(ad.getImage());
        }
        String filename = imageService.saveImage(image);
        ad.setImage(filename);
        adRepository.save(ad);
    }

    private Ads wrapAds(List<AdModel> ads, long total) {
        Ads result = new Ads();
        result.setCount((int) total);
        result.setResults(ads.stream()
                .map(adMapper::toAdDTO)
                .collect(java.util.stream.Collectors.toList()));
        return result;
    }

    private boolean isAdAuthorOrAdmin(AdModel ad, String username) {
        if (ad.getAuthor() == null || !ad.getAuthor().getUsername().equals(username)) {
            return userRepository.findByUsername(username)
                    .map(user -> user.getRole() == Role.ADMIN)
                    .orElse(false);
        }
        return true;
    }
}
