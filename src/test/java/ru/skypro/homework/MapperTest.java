package ru.skypro.homework;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.entity.AdsEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.AdsMapper;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb_mapper;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.liquibase.enabled=false"
})
class MapperTest {

    @Autowired
    private AdsMapper adsMapper;

    @Test
    void adsEntityToAdDto_shouldMapFieldsCorrectly() {
        UserEntity author = new UserEntity();
        author.setId(5);

        AdsEntity entity = new AdsEntity();
        entity.setPk(10);
        entity.setTitle("Продам телефон");
        entity.setPrice(1000);
        entity.setImage("/images/ads/test.jpg");
        entity.setAuthor(author);

        Ad dto = adsMapper.toDto(entity);

        assertEquals(10, dto.getPk());
        assertEquals("Продам телефон", dto.getTitle());
        assertEquals(1000, dto.getPrice());
        assertEquals("/images/ads/test.jpg", dto.getImage());
        assertEquals(5, dto.getAuthor());
    }

    @Test
    void createOrUpdateAdToEntity_shouldMapFields() {
        CreateOrUpdateAd dto = new CreateOrUpdateAd();
        dto.setTitle("Новое объявление");
        dto.setPrice(2000);
        dto.setDescription("Описание");

        AdsEntity entity = adsMapper.toEntity(dto);

        assertEquals("Новое объявление", entity.getTitle());
        assertEquals(2000, entity.getPrice());
        assertEquals("Описание", entity.getDescription());
    }
}