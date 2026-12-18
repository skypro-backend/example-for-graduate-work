package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Сервис управления объявлениями.
 * Реализует бизнес-логику CRUD-операций для объявлений с проверкой прав доступа.
 */
public interface AdService {

    /**
     * Получение всех объявлений с пагинацией.
     * @param pageable параметры пагинации
     * @return список всех объявлений
     */
    Ads getAllAds(Pageable pageable);

    /**
     * Создание нового объявления.
     * @param properties свойства объявления
     * @param image файл изображения
     * @param username имя автора
     * @return созданное объявление
     */
    Ad addAd(CreateOrUpdateAd properties, MultipartFile image, String username);

    /**
     * Получение объявлений текущего пользователя.
     * @param username имя пользователя
     * @return список объявлений пользователя
     */
    Ads getAdsMe(String username);

    /**
     * Получение объявления по ID.
     * @param id ID объявления
     * @return Optional с детальной информацией об объявлении
     */
    Optional<ExtendedAd> getAdById(Integer id);

    /**
     * Обновление объявления с проверкой прав доступа.
     * Доступно только автору или пользователю с ролью ADMIN.
     * @param id ID объявления
     * @param properties обновляемые данные
     * @param username имя пользователя
     * @return Optional с обновлённым объявлением
     */
    Optional<Ad> updateAd(Integer id, CreateOrUpdateAd properties, String username);

    /**
     * Удаление объявления с проверкой прав доступа.
     * Доступно только автору или пользователю с ролью ADMIN.
     * @param id ID объявления
     * @param username имя пользователя
     */
    void removeAd(Integer id, String username);

    /**
     * Обновление изображения объявления с проверкой прав доступа.
     * @param id ID объявления
     * @param image новое изображение
     * @param username имя пользователя
     */
    void updateImage(Integer id, MultipartFile image, String username);
}
