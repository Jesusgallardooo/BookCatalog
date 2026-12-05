package com.example.catalog.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BookRequestDTO(
        @NotBlank(message = "El ISBN es obligatorio")
        String isbn,

        @NotBlank(message = "El título es obligatorio")
        String title,

        @NotBlank(message = "El autor es obligatorio")
        String author,

        @Min(value = 1, message = "El año debe ser válido")
        int year
) {}