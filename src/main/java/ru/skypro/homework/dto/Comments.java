package ru.skypro.homework.dto;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Comments {

    private Integer count;

    private List<@Valid Comment> results = new ArrayList<>();
}

