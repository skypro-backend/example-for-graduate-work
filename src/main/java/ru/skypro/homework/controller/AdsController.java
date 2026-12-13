package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.service.AdsService;

@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequestMapping("/ads")
@RequiredArgsConstructor
public class AdsController {

    private final AdsService adsService;

    @GetMapping("/{id}")
    public ResponseEntity<ExtendedAd> getAds(@PathVariable("id") Integer id) {
        log.info("Получение информации об объявлении");
        return ResponseEntity.ok().body(adsService.getAds(id));
    }

    @GetMapping("/me")
    public ResponseEntity<Ads> getAdsMe() {
        log.info("Получение объявлений авторизованного пользователя");
        return ResponseEntity.ok().body(adsService.getAdsMe());
    }

    @GetMapping
    public ResponseEntity<Ads> getAllAds() {
        log.info("Получение всех объявлений");
        return ResponseEntity.ok().body(adsService.getAllAds());
    }

    @PostMapping
    public ResponseEntity<Ad> addAd(@RequestPart("properties") @Valid CreateOrUpdateAd properties, @RequestPart("image") MultipartFile image) {
        log.info("Добавление объявления");
        return ResponseEntity.status(HttpStatus.CREATED).body(adsService.addAd(properties, image));
    }

    @PatchMapping("/{id}/image") // +
    public ResponseEntity<byte[]> updateImage(@PathVariable("id") Integer id, @RequestPart("image") MultipartFile image) {
        log.info("Обновление картинки объявления");
        byte[] imageBytes = adsService.updateImage(id, image);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(imageBytes);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ad> updateAds(@PathVariable("id") Integer id, @RequestBody @Valid CreateOrUpdateAd createOrUpdateAd) {
        log.info("Обновление информации об объявлении");
        return ResponseEntity.ok(adsService.updateAds(id, createOrUpdateAd));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAd(@PathVariable("id") Integer id) {
        log.info("Удаление объявления");
        adsService.removeAd(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
