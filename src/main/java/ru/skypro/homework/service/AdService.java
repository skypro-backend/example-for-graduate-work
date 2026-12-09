package ru.skypro.homework.service;


import ru.skypro.homework.dto.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

/**
 * Сервис для работы с объявлениями.
 * Содержит бизнес-логику по созданию, редактированию и удалению объявлений.
 */
public interface AdService {
    /**
     * Получает список всех объявлений в системе.
     * @return объект {@link Ads}, содержащий количество и список объявлений.
     */
    Ads getAllAds();
    /**
     * Добавляет новое объявление.
     * @param email email автора объявления (текущего пользователя).
     * @param createAd DTO с данными для создания объявления.
     * @param image файл картинки (может быть null).
     * @return созданное объявление в виде DTO {@link Ad}.
     * @throws IOException если произошла ошибка при сохранении файла.
     */
    Ad addAd(String email, CreateOrUpdateAd createAd, MultipartFile image) throws IOException;
    /**
     * Получает список объявлений текущего авторизованного пользователя.
     * @param email email автора.
     * @return объект {@link Ads} с объявлениями пользователя.
     */
    Ads getAdsMe(String email);
    /**
     * Получает расширенную информацию об объявлении по его ID.
     * @param id ID объявления.
     * @return DTO {@link ExtendedAd} с полной информацией.
     */
    ExtendedAd getAds(Integer id);
    /**
     * Обновляет информацию об объявлении.
     * @param id ID объявления.
     * @param updateAd DTO с новыми данными.
     * @return обновленное объявление.
     */
    Ad updateAds(Integer id, CreateOrUpdateAd updateAd);
    /**
     * Удаляет объявление по ID.
     * @param id ID объявления.
     */
    void removeAd(Integer id);
    /**
     * Обновляет картинку объявления.
     * @param id ID объявления.
     * @param image новая картинка.
     * @throws IOException если произошла ошибка при сохранении файла.
     */
    void updateImage(Integer id, MultipartFile image) throws IOException;
    /**
     * Получает байты картинки объявления для отдачи клиенту.
     * @param id ID объявления.
     * @return массив байтов картинки.
     * @throws IOException если произошла ошибка при чтении файла.
     */
    byte[] getAdImage(Integer id) throws IOException;
}