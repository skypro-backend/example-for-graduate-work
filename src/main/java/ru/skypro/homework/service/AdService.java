package ru.skypro.homework.service;


import ru.skypro.homework.dto.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface AdService {
    Ads getAllAds();
    Ad addAd(String email, CreateOrUpdateAd createAd, MultipartFile image) throws IOException;
    Ads getAdsMe(String email);
    ExtendedAd getAds(Integer id);
    Ad updateAds(Integer id, CreateOrUpdateAd updateAd);
    void removeAd(Integer id);
    void updateImage(Integer id, MultipartFile image) throws IOException;
    byte[] getAdImage(Integer id) throws IOException;
}