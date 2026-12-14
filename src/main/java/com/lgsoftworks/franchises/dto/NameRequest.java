package com.lgsoftworks.franchises.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NameRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre debe tener como máximo 100 caracteres")
        String name
) {

    public NameRequest {
        name = name == null ? null : name.strip();
    }

}
