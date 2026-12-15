package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;
import ru.skypro.homework.entity.Ad;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;

    @Override
    public AdsDTO getAllAds() {
        List<AdDTO> results = adRepository.findAll().stream()
                .map(adMapper::toDTO)
                .collect(Collectors.toList());
        return new AdsDTO(results.size(), results);
    }

    @Override
    public AdDTO createAd(CreateOrUpdateAdDTO properties, byte[] image, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Author not found"));
        Ad ad = Ad.builder()
                .title(properties.getTitle())
                .description(properties.getDescription())
                .price(properties.getPrice())
                .author(author)
                .image(image)
                .build();
        return adMapper.toDTO(adRepository.save(ad));
    }

    @Override
    public ExtendedAdDTO getAdById(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        return adMapper.toExtendedDTO(ad);
    }

    @Override
    public AdDTO updateAd(Integer id, CreateOrUpdateAdDTO properties, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        ad.setTitle(properties.getTitle());
        ad.setDescription(properties.getDescription());
        ad.setPrice(properties.getPrice());
        return adMapper.toDTO(adRepository.save(ad));
    }

    @Override
    public void deleteAd(Integer id, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        adRepository.delete(ad);
    }

    @Override
    public AdsDTO getMyAds(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        List<AdDTO> results = adRepository.findByAuthorId(user.getId()).stream()
                .map(adMapper::toDTO)
                .collect(Collectors.toList());
        return new AdsDTO(results.size(), results);
    }

    // === Этап IV ===
    @Override
    public byte[] getImage(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        return ad.getImage();
    }

    @Override
    public void updateImage(Integer id, MultipartFile image, String username, boolean isAdmin) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + id));
        checkOwnership(ad, username, isAdmin);
        ad.setImage(toBytes(image));
        adRepository.save(ad);
    }

    private byte[] toBytes(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Image is empty");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only image files are allowed");
        }
        try {
            return file.getBytes();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read image", e);
        }
    }

    private void checkOwnership(Ad ad, String username, boolean isAdmin) {
        if (!isAdmin && !ad.getAuthor().getUsername().equals(username)) {
            throw new AccessDeniedException("Not authorized to modify this ad");
        }
    }
}