package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

/**
 * Сервис для работы с объявлениями.
 * Содержит методы создания, получения, обновления и удаления объявлений.
 */
public interface AdsService {

    /**
     * Получить все объявления.
     *
     * @return объект Ads со списком объявлений и их количеством
     */
    Ads getAllAds();

    /**
     * Создать новое объявление.
     *
     * @param createAd DTO с данными объявления
     * @param image    файл картинки (может быть null)
     * @return созданное объявление в виде DTO
     */
    Ad addAd(CreateOrUpdateAd createAd, MultipartFile image);

    /**
     * Получить расширенную информацию об объявлении по его id.
     *
     * @param id идентификатор объявления
     * @return DTO с расширенной информацией
     */
    ExtendedAd getAds(Integer id);

    /**
     * Удалить объявление по id.
     * Удалить может только автор или администратор.
     *
     * @param id идентификатор объявления
     */
    void removeAd(Integer id);

    /**
     * Обновить информацию об объявлении.
     *
     * @param id       идентификатор объявления
     * @param updateAd DTO с новыми данными
     * @return обновлённое объявление в виде DTO
     */
    Ad updateAds(Integer id, CreateOrUpdateAd updateAd);

    /**
     * Получить все объявления текущего авторизованного пользователя.
     *
     * @return объект Ads со списком объявлений пользователя
     */
    Ads getAdsMe();

    /**
     * Обновить картинку объявления.
     *
     * @param id    идентификатор объявления
     * @param image файл нового изображения
     * @return массив байтов загруженного файла
     */
    byte[] updateImage(Integer id, MultipartFile image);
}