package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.AdsEntity;
import ru.skypro.homework.model.UsersEntity;
import ru.skypro.homework.repositories.AdsRepository;
import ru.skypro.homework.repositories.UsersRepository;
import ru.skypro.homework.service.AdsService;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.PermissionService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdsServiceImpl implements AdsService {

    private final AdsRepository adsRepository;
    private final UsersRepository usersRepository;
    private final ImageService imageService;
    private final PermissionService permissionService;

    @Override
    @Transactional(readOnly = true)
    public Ads getAllAds() {
        List<AdsEntity> entities = adsRepository.findAll();
        return mapToAds(entities);
    }

    @Override
    @Transactional(readOnly = true)
    public Ads getAdsMe() {
        UsersEntity user = permissionService.getCurrentUser();
        List<AdsEntity> myAds = adsRepository.findAllByAuthorId(user.getId());
        return mapToAds(myAds);
    }

    @Override
    @Transactional(readOnly = true)
    public ExtendedAd getAds(Integer id) {
        AdsEntity adEntity = adsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено"));

        UsersEntity author = usersRepository.findById(adEntity.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автор объявления не найден"));

        ExtendedAd extendedAd = new ExtendedAd();
        extendedAd.setPk(adEntity.getPk());
        extendedAd.setTitle(adEntity.getTitle());
        extendedAd.setPrice(adEntity.getPrice());
        extendedAd.setDescription(adEntity.getDescription());
        extendedAd.setImage(adEntity.getImage());
        extendedAd.setAuthorFirstName(author.getFirstName());
        extendedAd.setAuthorLastName(author.getLastName());
        extendedAd.setEmail(author.getEmail());
        extendedAd.setPhone(author.getPhone());

        return extendedAd;
    }

    @Override
    @Transactional
    public Ad addAd(CreateOrUpdateAd properties, MultipartFile image) {
        UsersEntity user = permissionService.getCurrentUser();

        AdsEntity adEntity = new AdsEntity();
        adEntity.setAuthorId(user.getId());
        adEntity.setTitle(properties.getTitle());
        adEntity.setPrice(properties.getPrice());
        adEntity.setDescription(properties.getDescription());
        adEntity.setImage(imageService.updateImage(image,null));

        adsRepository.save(adEntity);

        return mapToAd(adEntity);
    }

    @Override
    @Transactional
    public Ad updateAds(Integer id, CreateOrUpdateAd properties) {
        AdsEntity adEntity = adsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено"));

        permissionService.checkAdAccess(adEntity);

        adEntity.setTitle(properties.getTitle());
        adEntity.setPrice(properties.getPrice());
        adEntity.setDescription(properties.getDescription());

        adsRepository.save(adEntity);

        return mapToAd(adEntity);
    }

    @Override
    @Transactional
    public void removeAd(Integer id) {
        AdsEntity adEntity = adsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено"));

        permissionService.checkAdAccess(adEntity);

        adsRepository.deleteById(id);
    }

    @Override
    @Transactional
    public byte[] updateImage(Integer id, MultipartFile image) {
        AdsEntity adEntity = adsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено"));

        permissionService.checkAdAccess(adEntity);

        adEntity.setImage(imageService.updateImage(image,adEntity.getImage()));
        adsRepository.save(adEntity);

        try {
            return image.getBytes();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка чтения файла", e);
        }
    }

    private Ad mapToAd(AdsEntity entity) {
        Ad ad = new Ad();
        ad.setPk(entity.getPk());
        ad.setAuthor(entity.getAuthorId());
        ad.setTitle(entity.getTitle());
        ad.setPrice(entity.getPrice());
        ad.setImage(entity.getImage());
        return ad;
    }

    private Ads mapToAds(List<AdsEntity> entities) {
        Ads ads = new Ads();
        ads.setCount(entities.size());
        ads.setResults(entities.stream().map(this::mapToAd).collect(Collectors.toList()));
        return ads;
    }

}
