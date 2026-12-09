package ru.skypro.homework.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "images")
public class ImageModel {

    @Id
    @Column(name = "filename", nullable = false, unique = true)
    private String filename;

    @Column(name = "content_type")
    private String contentType;

    @Column(name = "size")
    private Long size;

    @Lob
    @Column(name = "bytes")
    private byte[] bytes;
}
