package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

import java.util.Optional;

public interface AdService {

    Ads getAllAds();

    Ad addAd(CreateOrUpdateAd properties, MultipartFile image, String username);

    Ads getAdsMe(String username);

    Optional<ExtendedAd> getAdById(Integer id);

    Optional<Ad> updateAd(Integer id, CreateOrUpdateAd properties, String username);

    void removeAd(Integer id, String username);

    void updateImage(Integer id, MultipartFile image, String username);
}
