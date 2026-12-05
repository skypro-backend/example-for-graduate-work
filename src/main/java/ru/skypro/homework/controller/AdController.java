package ru.skypro.homework.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.service.AdService;

import java.security.Principal;

@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
@RequestMapping("/ads")
public class AdController {

    private final AdService adService;

    @GetMapping
    public ResponseEntity<Ads> getAllAds() {
        return ResponseEntity.ok(adService.getAllAds());
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Ad> addAd(@RequestParam("image") MultipartFile image,
                                    @RequestParam("properties") CreateOrUpdateAd properties,
                                    Principal principal) {
        return ResponseEntity.status(201).body(adService.addAd(properties, image, principal.getName()));
    }

    @GetMapping("/me")
    public ResponseEntity<Ads> getAdsMe(Principal principal) {
        return ResponseEntity.ok(adService.getAdsMe(principal.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExtendedAd> getAds(@PathVariable Integer id) {
        return ResponseEntity.ok(adService.getAdById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ad> updateAds(@PathVariable Integer id,
                                        @RequestBody CreateOrUpdateAd properties,
                                        Principal principal) {
        return ResponseEntity.ok(adService.updateAd(id, properties, principal.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAd(@PathVariable Integer id, Principal principal) {
        adService.removeAd(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/image")
    public ResponseEntity<Void> updateImage(@PathVariable Integer id,
                                            @RequestParam("image") MultipartFile image,
                                            Principal principal) {
        adService.updateImage(id, image, principal.getName());
        return ResponseEntity.ok().build();
    }
}
