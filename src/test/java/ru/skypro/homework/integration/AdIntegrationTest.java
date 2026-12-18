package ru.skypro.homework.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.Register;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Интеграционные тесты для Ad API.
 * Проверяют полный цикл CRUD-операций с HTTP-запросами.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AdIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String testPassword;
    private final String TEST_USERNAME = "testuser";

    @BeforeEach
    void setUp() throws Exception {
        testPassword = "password123";

        // Регистрируем тестового пользователя
        Register register = new Register();
        register.setUsername(TEST_USERNAME);
        register.setPassword(testPassword);
        register.setFirstName("Test");
        register.setLastName("User");

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(register)))
                .andExpect(status().isCreated());
    }

    @Test
    void login_shouldReturn200WhenCredentialsAreValid() throws Exception {
        // Выполнение и проверка
        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + TEST_USERNAME + "\",\"password\":\"" + testPassword + "\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void login_shouldReturn401WhenCredentialsAreInvalid() throws Exception {
        // Выполнение и проверка
        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + TEST_USERNAME + "\",\"password\":\"wrongpassword\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void register_shouldReturn201WhenUserIsNew() throws Exception {
        // Подготовка
        Register register = new Register();
        register.setUsername("newuser");
        register.setPassword("newpassword123");
        register.setFirstName("New");
        register.setLastName("User");

        // Выполнение и проверка
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(register)))
                .andExpect(status().isCreated());
    }

    @Test
    void register_shouldReturn400WhenUsernameExists() throws Exception {
        // Подготовка
        Register register = new Register();
        register.setUsername(TEST_USERNAME);
        register.setPassword("anotherpassword123");

        // Выполнение и проверка
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(register)))
                .andExpect(status().isBadRequest());
    }

    @WithMockUser(username = "testuser")
    @Test
    void createAd_shouldReturn201AndId() throws Exception {
        // Подготовка
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Test Ad Title");
        adDto.setPrice(5000);
        adDto.setDescription("Test ad description text");

        // Выполнение и проверка
        mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andExpect(content().string("[0-9]+"));
    }

    @WithMockUser(username = "testuser")
    @Test
    void getAllAds_shouldReturn200WithAdsList() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad for list");
        adDto.setPrice(1000);
        adDto.setDescription("Description text");

        mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated());

        // Выполнение и проверка
        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(1))
                .andExpect(jsonPath("$.results").isArray());
    }

    @WithMockUser(username = "testuser")
    @Test
    void getAdById_shouldReturn200WhenFound() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad to get");
        adDto.setPrice(2000);
        adDto.setDescription("Another description");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Выполнение и проверка
        mockMvc.perform(get("/ads/" + adId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Ad to get"));
    }

    @Test
    void getAdById_shouldReturn404WhenNotFound() throws Exception {
        // Выполнение и проверка
        mockMvc.perform(get("/ads/99999"))
                .andExpect(status().isNotFound());
    }

    @WithMockUser(username = "testuser")
    @Test
    void updateAd_shouldReturn200WhenUserIsAuthor() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Original Title");
        adDto.setPrice(3000);
        adDto.setDescription("Original description text");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Обновление
        CreateOrUpdateAd updateDto = new CreateOrUpdateAd();
        updateDto.setTitle("Updated Title");
        updateDto.setPrice(4000);
        updateDto.setDescription("Updated description text");

        // Выполнение и проверка
        mockMvc.perform(patch("/ads/" + adId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk());
    }

    @WithMockUser(username = "testuser")
    @Test
    void deleteAd_shouldReturn204WhenUserIsAuthor() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad to delete");
        adDto.setPrice(1500);
        adDto.setDescription("Delete me description");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Выполнение и проверка
        mockMvc.perform(delete("/ads/" + adId))
                .andExpect(status().isNoContent());
    }
}
