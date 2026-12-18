package ru.skypro.homework.model;

import javax.persistence.*;
import lombok.Data;

/**
 * JPA-сущность изображения (резервное хранилище в БД).
 * Соответствует таблице images в БД.
 * Основное хранение — в файловой системе, это — резервная копия.
 */
@Data
@Entity
@Table(name = "images")
public class ImageModel {

    /** Уникальное имя файла (первичный ключ) */
    @Id
    @Column(name = "filename", nullable = false, unique = true)
    private String filename;

    /** MIME-тип изображения (image/png, image/jpeg и т.д.) */
    @Column(name = "content_type")
    private String contentType;

    /** Размер файла в байтах */
    @Column(name = "size")
    private Long size;

    /** Байты изображения (резервное хранилище) */
    @Lob
    @Column(name = "bytes")
    private byte[] bytes;
}
