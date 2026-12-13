package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

public interface AdsService {

    ExtendedAd getAds(Integer id);

    Ads getAdsMe();

    Ads getAllAds();

    Ad addAd(CreateOrUpdateAd properties, MultipartFile image);

    Ad updateAds(Integer id, CreateOrUpdateAd properties);

    byte[] updateImage(Integer id, MultipartFile image);

    void removeAd(Integer id);
}
