package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.service.AdService;

import java.util.Collections;
import java.util.Optional;

@Service
public class AdServiceImpl implements AdService {

    private static final Ads EMPTY_ADS = createEmptyAds();

    private static Ads createEmptyAds() {
        Ads ads = new Ads();
        ads.setCount(0);
        ads.setResults(Collections.emptyList());
        return ads;
    }

    @Override
    public Ads getAllAds() {
        return EMPTY_ADS;
    }

    @Override
    public Ad addAd(CreateOrUpdateAd properties, MultipartFile image, String username) {
        Ad ad = new Ad();
        ad.setPk(0);
        ad.setAuthor(0);
        ad.setTitle("");
        ad.setPrice(0);
        ad.setImage("");
        return ad;
    }

    @Override
    public Ads getAdsMe(String username) {
        return EMPTY_ADS;
    }

    @Override
    public Optional<ExtendedAd> getAdById(Integer id) {
        ExtendedAd ad = new ExtendedAd();
        ad.setPk(id);
        ad.setTitle("");
        ad.setPrice(0);
        ad.setDescription("");
        ad.setImage("");
        ad.setAuthorFirstName("");
        ad.setAuthorLastName("");
        ad.setEmail("");
        ad.setPhone("");
        return Optional.of(ad);
    }

    @Override
    public Optional<Ad> updateAd(Integer id, CreateOrUpdateAd properties, String username) {
        Ad ad = new Ad();
        ad.setPk(id);
        ad.setAuthor(0);
        ad.setTitle("");
        ad.setPrice(0);
        ad.setImage("");
        return Optional.of(ad);
    }

    @Override
    public void removeAd(Integer id, String username) {
        // TODO: implement
    }

    @Override
    public void updateImage(Integer id, MultipartFile image, String username) {
        // TODO: implement
    }
}
