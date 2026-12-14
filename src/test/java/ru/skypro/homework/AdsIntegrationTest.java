package ru.skypro.homework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.repository.UserRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb_ads;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.liquibase.enabled=false"
})
public class AdsIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        // Создаём пользователя в H2, чтобы SecurityUtils его нашёл
        if (userRepository.findByEmail("user@mail.ru").isEmpty()) {
            UserEntity user = new UserEntity();
            user.setEmail("user@mail.ru");
            user.setPassword("$2a$10$dummyHashForTestsOnly123456789012345678901234567890");
            user.setFirstName("Иван");
            user.setLastName("Иванов");
            user.setPhone("+79991234567");
            user.setRole(Role.USER);
            userRepository.save(user);
        }
    }

    @Test
    void getAllAds_withoutAuth_shouldReturn200() throws Exception {
        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").exists())
                .andExpect(jsonPath("$.results").isArray());
    }

    @Test
    void createAd_withoutAuth_shouldReturn401() throws Exception {
        MockMultipartFile image = new MockMultipartFile(
                "image", "test.jpg", MediaType.IMAGE_JPEG_VALUE, "test-image".getBytes());

        mockMvc.perform(multipart("/ads")
                        .file(image)
                        .param("properties", "{\"title\":\"Тест\",\"price\":100,\"description\":\"Описание тестовое\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "user@mail.ru", roles = "USER")
    void createAd_withAuth_shouldReturn201() throws Exception {
        MockMultipartFile image = new MockMultipartFile(
                "image", "test.jpg", MediaType.IMAGE_JPEG_VALUE, "test-image".getBytes());

        mockMvc.perform(multipart("/ads")
                        .file(image)
                        .param("properties", "{\"title\":\"Тест\",\"price\":100,\"description\":\"Описание тестовое\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Тест"))
                .andExpect(jsonPath("$.price").value(100));
    }
}