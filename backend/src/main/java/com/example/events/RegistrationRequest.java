package com.example.events;

import jakarta.validation.constraints.NotBlank;

public record RegistrationRequest(
        @NotBlank String nombre,
        @NotBlank String apellido,
        @NotBlank String numeroDocumento
) {
}
