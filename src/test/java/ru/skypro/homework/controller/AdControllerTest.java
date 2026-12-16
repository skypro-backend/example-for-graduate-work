package ru.skypro.homework.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AdControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllAds_shouldReturn200() throws Exception {
        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void getAdById_shouldReturn200() throws Exception {
        // Сначала создадим объявление через register + createAd
        registerUser("ivan", "password123");
        createAd("ivan", "Велосипед", 5000);

        mockMvc.perform(get("/ads/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Велосипед"));
    }

    @Test
    void getAdImage_shouldReturn200WithoutAuth() throws Exception {
        // Создадим объявление с картинкой
        registerUser("ivan", "password123");
        createAdWithImage("ivan", "Велосипед", 5000, new byte[]{1, 2, 3});

        mockMvc.perform(get("/ads/1/image"))
                .andExpect(status().isOk());
    }

    @Test
    void createAd_shouldReturn201() throws Exception {
        registerUser("ivan", "password123");

        MockMultipartFile properties = new MockMultipartFile(
                "properties", "", "application/json",
                "{\"title\":\"Велосипед\",\"price\":5000,\"description\":\"тест\"}".getBytes()
        );
        MockMultipartFile image = new MockMultipartFile(
                "image", "bike.jpg", "image/jpeg", new byte[]{1, 2, 3}
        );

        mockMvc.perform(multipart("/ads")
                        .file(properties)
                        .file(image)
                        .with(httpBasic("ivan", "password123")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Велосипед"));
    }

    @Test
    void createAd_shouldReturn401WithoutAuth() throws Exception {
        MockMultipartFile properties = new MockMultipartFile(
                "properties", "", "application/json",
                "{\"title\":\"Велосипед\",\"price\":5000,\"description\":\"тест\"}".getBytes()
        );
        MockMultipartFile image = new MockMultipartFile(
                "image", "bike.jpg", "image/jpeg", new byte[]{1, 2, 3}
        );

        mockMvc.perform(multipart("/ads")
                        .file(properties)
                        .file(image))
                .andExpect(status().isUnauthorized());
    }

    // Вспомогательные методы
    private void registerUser(String username, String password) throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + username + "\",\"password\":\"" + password +
                                "\",\"firstName\":\"Иван\",\"lastName\":\"Иванов\"," +
                                "\"phone\":\"+7(900)123-45-67\",\"role\":\"USER\"}"))
                .andExpect(status().isCreated());
    }

    private void createAd(String username, String title, int price) throws Exception {
        MockMultipartFile properties = new MockMultipartFile(
                "properties", "", "application/json",
                "{\"title\":\"" + title + "\",\"price\":" + price + ",\"description\":\"тест\"}".getBytes()
        );
        MockMultipartFile image = new MockMultipartFile(
                "image", "bike.jpg", "image/jpeg", new byte[]{1, 2, 3}
        );

        mockMvc.perform(multipart("/ads")
                        .file(properties)
                        .file(image)
                        .with(httpBasic(username, "password123")))
                .andExpect(status().isCreated());
    }

    private void createAdWithImage(String username, String title, int price, byte[] imageBytes) throws Exception {
        MockMultipartFile properties = new MockMultipartFile(
                "properties", "", "application/json",
                "{\"title\":\"" + title + "\",\"price\":" + price + ",\"description\":\"тест\"}".getBytes()
        );
        MockMultipartFile image = new MockMultipartFile(
                "image", "bike.jpg", "image/jpeg", imageBytes
        );

        mockMvc.perform(multipart("/ads")
                        .file(properties)
                        .file(image)
                        .with(httpBasic(username, "password123")))
                .andExpect(status().isCreated());
    }
}