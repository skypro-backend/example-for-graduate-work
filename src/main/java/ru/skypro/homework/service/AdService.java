package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;

public interface AdService {
    AdsDTO getAllAds();
    AdDTO createAd(CreateOrUpdateAdDTO properties, byte[] image, String username);
    ExtendedAdDTO getAdById(Integer id);
    AdDTO updateAd(Integer id, CreateOrUpdateAdDTO properties, String username, boolean isAdmin);
    void deleteAd(Integer id, String username, boolean isAdmin);
    AdsDTO getMyAds(String username);

    // Этап IV
    byte[] getImage(Integer id);
    void updateImage(Integer id, MultipartFile image, String username, boolean isAdmin);
}