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
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.dto.Register;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Интеграционные тесты для Comment API.
 * Проверяют CRUD-операции комментариев и проверку прав доступа.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CommentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String testPassword;
    private final String TEST_USERNAME = "commentuser";

    @BeforeEach
    void setUp() throws Exception {
        testPassword = "password123";

        // Регистрируем тестового пользователя
        Register register = new Register();
        register.setUsername(TEST_USERNAME);
        register.setPassword(testPassword);
        register.setFirstName("Comment");
        register.setLastName("User");

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(register)))
                .andExpect(status().isCreated());
    }

    @WithMockUser(username = "commentuser")
    @Test
    void addComment_shouldReturn200() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad for comments");
        adDto.setPrice(1000);
        adDto.setDescription("Ad with comments");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Создание комментария
        CreateOrUpdateComment commentDto = new CreateOrUpdateComment();
        commentDto.setText("This is a test comment");

        // Выполнение и проверка
        mockMvc.perform(post("/ads/" + adId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commentDto)))
                .andExpect(status().isOk());
    }

    @WithMockUser(username = "commentuser")
    @Test
    void getComments_shouldReturnEmptyList() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad no comments");
        adDto.setPrice(500);
        adDto.setDescription("Ad without any comments");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Выполнение и проверка
        mockMvc.perform(get("/ads/" + adId + "/comments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0))
                .andExpect(jsonPath("$.results").isArray());
    }

    @WithMockUser(username = "commentuser")
    @Test
    void getComments_shouldReturnCommentsList() throws Exception {
        // Подготовка — создаём объявление
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad with comments");
        adDto.setPrice(2000);
        adDto.setDescription("Ad with multiple comments");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        // Создаём первый комментарий
        CreateOrUpdateComment comment1 = new CreateOrUpdateComment();
        comment1.setText("First comment text here");
        mockMvc.perform(post("/ads/" + adId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(comment1)))
                .andExpect(status().isOk());

        // Создаём второй комментарий
        CreateOrUpdateComment comment2 = new CreateOrUpdateComment();
        comment2.setText("Second comment text");
        mockMvc.perform(post("/ads/" + adId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(comment2)))
                .andExpect(status().isOk());

        // Выполнение и проверка
        mockMvc.perform(get("/ads/" + adId + "/comments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(2));
    }

    @WithMockUser(username = "commentuser")
    @Test
    void deleteComment_shouldReturn204() throws Exception {
        // Подготовка — создаём объявление и комментарий
        CreateOrUpdateAd adDto = new CreateOrUpdateAd();
        adDto.setTitle("Ad with deletable comment");
        adDto.setPrice(1500);
        adDto.setDescription("Ad for comment deletion test");

        String adId = mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        CreateOrUpdateComment commentDto = new CreateOrUpdateComment();
        commentDto.setText("Comment to delete");

        mockMvc.perform(post("/ads/" + adId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commentDto)))
                .andExpect(status().isOk());

        // Выполнение и проверка (предполагаем, что comment id = 1)
        mockMvc.perform(delete("/ads/" + adId + "/comments/1"))
                .andExpect(status().isNoContent());
    }
}
