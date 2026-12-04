package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;

import java.util.List;

@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
public class AdsController {

    @GetMapping("/ads/{id}")
    public ResponseEntity<ExtendedAd> getAds(@PathVariable("id") Integer id) {
        return ResponseEntity.ok().build();
    }


    @GetMapping("/ads/me")
    public ResponseEntity<Ads> getAdsMe() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/ads")
    public ResponseEntity<Ads> getAllAds() {
        return ResponseEntity.ok().build();
    }

    @PostMapping("/ads")
    public ResponseEntity<Ad> addAd(@RequestPart(value = "properties", required = true) @Valid CreateOrUpdateAd properties, @RequestPart(value = "image", required = true) MultipartFile image) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/ads/{id}/image")
    public ResponseEntity<List<byte[]>> updateImage(@PathVariable("id") Integer id, @RequestPart(value = "image", required = true) MultipartFile image) {
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/ads/{id}")
    public ResponseEntity<Ad> updateAds(@PathVariable("id") Integer id, @RequestBody(required = false) @Nullable @Valid CreateOrUpdateAd createOrUpdateAd) {
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/ads/{id}")
    public ResponseEntity<Void> removeAd(@PathVariable("id") Integer id) {
        return ResponseEntity.ok().build();
    }

}
