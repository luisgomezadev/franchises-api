package com.lgsoftworks.franchises.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductRequest(
        @NotBlank(message = "El nombre del producto es obligatorio")
        @Size(max = 100, message = "El nombre del producto debe tener como máximo 100 caracteres")
        String name,
        @NotNull(message = "El stock del producto es obligatorio")
        @PositiveOrZero(message = "El stock del producto no puede ser negativo")
        Integer stock
) {
    public ProductRequest {
        name = name == null ? null : name.strip();
    }
}
