package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.model.ImageEntity;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;
    private final ImageService imageService;

    private UserEntity getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Ads getAllAds() {
        List<Ad> ads = adRepository.findAll().stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());
        Ads result = new Ads();
        result.setCount(ads.size());
        result.setResults(ads);
        return result;
    }

    public Ad addAd(CreateOrUpdateAd dto, MultipartFile image) throws IOException {
        UserEntity author = getCurrentUser();
        AdEntity entity = new AdEntity();
        entity.setTitle(dto.getTitle());
        entity.setPrice(dto.getPrice());
        entity.setDescription(dto.getDescription());
        entity.setAuthor(author);

        if (image != null && !image.isEmpty()) {
            ImageEntity savedImage = imageService.saveImage(image);
            entity.setImage(imageService.getImageUrl(savedImage.getId()));
        }

        AdEntity saved = adRepository.save(entity);
        return adMapper.toDto(saved);
    }

    public Optional<Ad> getAdById(Long id) {
        return adRepository.findById(id).map(adMapper::toDto);
    }

    public void deleteAd(Long id) {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ad not found"));
        UserEntity current = getCurrentUser();
        if (!ad.getAuthor().getId().equals(current.getId())
                && !current.getRole().name().equals("ADMIN")) {
            throw new AccessDeniedException("You are not owner");
        }
        adRepository.delete(ad);
    }

    public Optional<ExtendedAd> getExtendedAdById(Long id) {
        return adRepository.findById(id).map(ad -> {
            ExtendedAd dto = new ExtendedAd();
            dto.setPk(ad.getId().intValue());
            dto.setTitle(ad.getTitle());
            dto.setPrice(ad.getPrice());
            dto.setDescription(ad.getDescription());
            dto.setImage(ad.getImage());
            if (ad.getAuthor() != null) {
                dto.setAuthorFirstName(ad.getAuthor().getFirstName());
                dto.setAuthorLastName(ad.getAuthor().getLastName());
                dto.setEmail(ad.getAuthor().getUsername());
                dto.setPhone(ad.getAuthor().getPhone());
            }
            return dto;
        });
    }

    public Optional<Ad> updateAd(Long id, CreateOrUpdateAd dto) {
        return adRepository.findById(id).map(ad -> {
            UserEntity current = getCurrentUser();
            if (!ad.getAuthor().getId().equals(current.getId())
                    && !current.getRole().name().equals("ADMIN")) {
                throw new AccessDeniedException("You are not owner");
            }
            ad.setTitle(dto.getTitle());
            ad.setPrice(dto.getPrice());
            ad.setDescription(dto.getDescription());
            return adMapper.toDto(adRepository.save(ad));
        });
    }

    public Ads getAdsByCurrentUser() {
        UserEntity current = getCurrentUser();
        List<Ad> ads = adRepository.findAllByAuthorId(current.getId()).stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());
        Ads result = new Ads();
        result.setCount(ads.size());
        result.setResults(ads);
        return result;
    }

    public void updateAdImage(Long id, MultipartFile image) throws IOException {
        AdEntity ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));
        UserEntity current = getCurrentUser();
        if (!ad.getAuthor().getId().equals(current.getId())
                && !current.getRole().name().equals("ADMIN")) {
            throw new AccessDeniedException("You are not owner");
        }
        ImageEntity savedImage = imageService.saveImage(image);
        ad.setImage(imageService.getImageUrl(savedImage.getId()));
        adRepository.save(ad);
    }
}