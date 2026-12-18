package ru.skypro.homework.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.exception.AdNotFoundException;
import ru.skypro.homework.exception.UserNotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doAnswer;

/**
 * Unit-тесты для AdServiceImpl.
 * Проверяют бизнес-логику сервиса объявлений с проверкой прав доступа.
 */
@ExtendWith(MockitoExtension.class)
class AdServiceImplTest {

    @Mock
    private AdRepository adRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AdMapper adMapper;

    @Mock
    private ImageService imageService;

    private AdServiceImpl adService;

    private UserModel author;
    private AdModel testAd;

    @BeforeEach
    void setUp() {
        adService = new AdServiceImpl(adRepository, userRepository, adMapper, imageService);

        author = new UserModel();
        author.setId(1);
        author.setUsername("author");
        author.setRole(Role.USER);

        testAd = new AdModel();
        testAd.setId(1);
        testAd.setTitle("Test Ad");
        testAd.setPrice(1000);
        testAd.setDescription("Test description");
        testAd.setAuthor(author);
        testAd.setImage("ad_image.jpg");
    }

    @Test
    void getAllAds_shouldReturnAdsWhenExist() {
        // Подготовка
        Page<AdModel> page = new PageImpl<>(List.of(testAd));
        when(adRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(adMapper.toAdDTO(testAd)).thenReturn(new ru.skypro.homework.dto.Ad());

        // Выполнение
        Ads result = adService.getAllAds(Pageable.unpaged());

        // Проверка
        assertNotNull(result);
        assertEquals(1, result.getCount());
        assertEquals(1, result.getResults().size());
    }

    @Test
    void getAllAds_shouldReturnEmptyListWhenNoAds() {
        // Подготовка
        Page<AdModel> page = new PageImpl<>(List.of());
        when(adRepository.findAll(any(Pageable.class))).thenReturn(page);

        // Выполнение
        Ads result = adService.getAllAds(Pageable.unpaged());

        // Проверка
        assertNotNull(result);
        assertEquals(0, result.getCount());
        assertTrue(result.getResults().isEmpty());
    }

    @Test
    void addAd_shouldCreateAdWhenUserExists() {
        // Подготовка
        CreateOrUpdateAd createDto = new CreateOrUpdateAd();
        createDto.setTitle("New Ad");
        createDto.setPrice(5000);
        createDto.setDescription("New description");

        AdModel savedAd = new AdModel();
        savedAd.setId(10);
        savedAd.setTitle("New Ad");

        when(userRepository.findByUsername("author")).thenReturn(Optional.of(author));
        when(adMapper.toAdEntity(any(CreateOrUpdateAd.class), any(UserModel.class))).thenReturn(savedAd);
        when(imageService.saveImage(any())).thenReturn("new_ad_image.jpg");
        when(adRepository.save(any(AdModel.class))).thenReturn(savedAd);
        when(adMapper.toAdDTO(savedAd)).thenReturn(new ru.skypro.homework.dto.Ad());

        // Выполнение
        Ad result = adService.addAd(createDto, null, "author");

        // Проверка
        assertNotNull(result);
        verify(adRepository).save(any(AdModel.class));
        verify(imageService).saveImage(any());
    }

    @Test
    void addAd_shouldThrowWhenUserNotFound() {
        // Подготовка
        CreateOrUpdateAd createDto = new CreateOrUpdateAd();
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        // Выполнение и проверка
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> adService.addAd(createDto, null, "unknown")
        );
        assertEquals(ErrorMessages.USER_NOT_FOUND, exception.getMessage());
    }

    @Test
    void getAdById_shouldReturnAdWhenFound() {
        // Подготовка
        ExtendedAd expectedDto = new ExtendedAd();
        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));
        when(adMapper.toExtendedAdDTO(testAd)).thenReturn(expectedDto);

        // Выполнение
        Optional<ExtendedAd> result = adService.getAdById(1);

        // Проверка
        assertTrue(result.isPresent());
        assertEquals(expectedDto, result.get());
    }

    @Test
    void getAdById_shouldReturnEmptyWhenNotFound() {
        // Подготовка
        when(adRepository.findById(999)).thenReturn(Optional.empty());

        // Выполнение
        Optional<ExtendedAd> result = adService.getAdById(999);

        // Проверка
        assertTrue(result.isEmpty());
    }

    @Test
    void updateAd_shouldUpdateWhenUserIsAuthor() {
        // Подготовка
        CreateOrUpdateAd updateDto = new CreateOrUpdateAd();
        updateDto.setTitle("Updated Title");

        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));
        doAnswer(invocation -> {
            AdModel ad = invocation.getArgument(0);
            ad.setTitle("Updated Title");
            return null;
        }).when(adMapper).updateAdFromDTO(any(AdModel.class), any(CreateOrUpdateAd.class));
        when(adRepository.save(any(AdModel.class))).thenReturn(testAd);
        when(adMapper.toAdDTO(any(AdModel.class))).thenReturn(new ru.skypro.homework.dto.Ad());

        // Выполнение
        Optional<Ad> result = adService.updateAd(1, updateDto, "author");

        // Проверка
        assertTrue(result.isPresent());
        verify(adRepository).save(any(AdModel.class));
    }

    @Test
    void updateAd_shouldReturnEmptyWhenUserIsNotAuthor() {
        // Подготовка
        CreateOrUpdateAd updateDto = new CreateOrUpdateAd();

        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));

        // Выполнение
        Optional<Ad> result = adService.updateAd(1, updateDto, "other_user");

        // Проверка
        assertTrue(result.isEmpty());
        verify(adRepository, never()).save(any());
    }

    @Test
    void removeAd_shouldDeleteWhenUserIsAuthor() {
        // Подготовка
        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));

        // Выполнение
        adService.removeAd(1, "author");

        // Проверка
        verify(adRepository).delete(testAd);
    }

    @Test
    void removeAd_shouldThrowWhenAdNotFound() {
        // Подготовка
        when(adRepository.findById(999)).thenReturn(Optional.empty());

        // Выполнение и проверка
        AdNotFoundException exception = assertThrows(
                AdNotFoundException.class,
                () -> adService.removeAd(999, "author")
        );
        assertEquals(ErrorMessages.AD_NOT_FOUND, exception.getMessage());
    }

    @Test
    void removeAd_shouldThrowAccessDeniedWhenUserIsNotAuthor() {
        // Подготовка
        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));
        when(userRepository.findByUsername("other_user")).thenReturn(Optional.of(
                createUser("other_user", Role.USER)
        ));

        // Выполнение и проверка
        assertThrows(
                AccessDeniedException.class,
                () -> adService.removeAd(1, "other_user")
        );
        verify(adRepository, never()).delete(any());
    }

    @Test
    void removeAd_shouldAllowAdminToDelete() {
        // Подготовка
        UserModel admin = createUser("admin", Role.ADMIN);
        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(admin));

        // Выполнение
        adService.removeAd(1, "admin");

        // Проверка
        verify(adRepository).delete(testAd);
    }

    private UserModel createUser(String username, Role role) {
        UserModel user = new UserModel();
        user.setUsername(username);
        user.setRole(role);
        return user;
    }
}
