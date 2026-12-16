package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.entity.Ad;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.impl.AdServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdServiceTest {

    @Mock
    private AdRepository adRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AdMapper adMapper;

    @InjectMocks
    private AdServiceImpl adService;

    @Test
    void getAllAds_shouldReturnAdsDTO() {
        // given
        Ad ad = Ad.builder().id(1).title("Велосипед").price(5000).build();
        AdDTO dto = AdDTO.builder()
                .pk(1).author(1).title("Велосипед").price(5000).image("/ads/1/image")
                .build();
        when(adRepository.findAll()).thenReturn(List.of(ad));
        when(adMapper.toDTO(ad)).thenReturn(dto);

        // when
        AdsDTO result = adService.getAllAds();

        // then
        assertNotNull(result);
        assertEquals(1, result.getCount());
        assertEquals(1, result.getResults().size());
        assertEquals("Велосипед", result.getResults().get(0).getTitle());
    }

    @Test
    void createAd_shouldReturnAdDTO() {
        // given
        User author = User.builder().id(1).username("ivan").build();
        CreateOrUpdateAdDTO properties = new CreateOrUpdateAdDTO();
        properties.setTitle("Велосипед");
        properties.setPrice(5000);
        properties.setDescription("тест");
        byte[] image = new byte[]{1, 2, 3};

        Ad ad = Ad.builder().id(1).title("Велосипед").price(5000).author(author).build();
        AdDTO dto = AdDTO.builder()
                .pk(1).author(1).title("Велосипед").price(5000).image("/ads/1/image")
                .build();

        when(userRepository.findByUsername("ivan")).thenReturn(Optional.of(author));
        when(adRepository.save(any(Ad.class))).thenReturn(ad);
        when(adMapper.toDTO(ad)).thenReturn(dto);

        // when
        AdDTO result = adService.createAd(properties, image, "ivan");

        // then
        assertNotNull(result);
        assertEquals("Велосипед", result.getTitle());
        assertEquals(5000, result.getPrice());
        verify(adRepository).save(any(Ad.class));
    }

    @Test
    void getAdById_shouldThrowNotFoundException() {
        // given
        when(adRepository.findById(999)).thenReturn(Optional.empty());

        // when & then
        assertThrows(NotFoundException.class, () -> adService.getAdById(999));
    }

    @Test
    void updateAd_shouldThrowNotFoundException() {
        // given
        when(adRepository.findById(999)).thenReturn(Optional.empty());
        CreateOrUpdateAdDTO properties = new CreateOrUpdateAdDTO();

        // when & then
        assertThrows(NotFoundException.class,
                () -> adService.updateAd(999, properties, "ivan", false));
    }

    @Test
    void deleteAd_shouldThrowNotFoundException() {
        // given
        when(adRepository.findById(999)).thenReturn(Optional.empty());

        // when & then
        assertThrows(NotFoundException.class,
                () -> adService.deleteAd(999, "ivan", false));
    }
}