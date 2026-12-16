package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;
/** Сервис работы с объявлениями. */
public interface AdService {

    /**
     * Возвращает список всех объявлений.
     *
     * @return DTO со списком объявлений и их количеством
     */
    AdsDTO getAllAds();

    /**
     * Создаёт новое объявление от имени указанного автора.
     *
     * @param properties данные объявления (title, price, description)
     * @param image      байты картинки объявления
     * @param username   логин автора
     * @return созданное объявление
     */
    AdDTO createAd(CreateOrUpdateAdDTO properties, byte[] image, String username);

    /**
     * Возвращает объявление по идентификатору с данными автора.
     *
     * @param id идентификатор объявления
     * @return расширенное представление объявления
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    ExtendedAdDTO getAdById(Integer id);

    /**
     * Обновляет объявление. Разрешено только автору или администратору.
     *
     * @param id         идентификатор объявления
     * @param properties новые данные
     * @param username   логин текущего пользователя
     * @param isAdmin    флаг роли ADMIN
     * @return обновлённое объявление
     */
    AdDTO updateAd(Integer id, CreateOrUpdateAdDTO properties, String username, boolean isAdmin);

    /**
     * Удаляет объявление. Разрешено только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param username логин текущего пользователя
     * @param isAdmin  флаг роли ADMIN
     */
    void deleteAd(Integer id, String username, boolean isAdmin);

    /**
     * Возвращает объявления указанного автора.
     *
     * @param username логин пользователя
     * @return список объявлений автора
     */
    AdsDTO getMyAds(String username);

    /**
     * Возвращает байты картинки объявления.
     *
     * @param id идентификатор объявления
     * @return байты картинки или {@code null}, если не задана
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    byte[] getImage(Integer id);

    /**
     * Обновляет картинку объявления. Разрешено только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param image    загружаемый файл-картинка
     * @param username логин текущего пользователя
     * @param isAdmin  флаг роли ADMIN
     */
    void updateImage(Integer id, MultipartFile image, String username, boolean isAdmin);
}