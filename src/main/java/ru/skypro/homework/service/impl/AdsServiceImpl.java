package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.service.AdsService;

@Service
public class AdsServiceImpl implements AdsService {

    @Override
    public Ads getAllAds() {
        return new Ads();
    }

    @Override
    public Ad addAd(CreateOrUpdateAd createAd, MultipartFile image) {
        return new Ad();
    }

    @Override
    public ExtendedAd getAds(Integer id) {
        return new ExtendedAd();
    }

    @Override
    public void removeAd(Integer id) {
    }

    @Override
    public Ad updateAds(Integer id, CreateOrUpdateAd updateAd) {
        return new Ad();
    }

    @Override
    public Ads getAdsMe() {
        return new Ads();
    }

    @Override
    public byte[] updateImage(Integer id, MultipartFile image) {
        return new byte[0];
    }
}