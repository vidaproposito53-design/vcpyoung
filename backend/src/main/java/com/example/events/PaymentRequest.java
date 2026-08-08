package com.example.events;

public record PaymentRequest(
        Long registrationId,
        String nombre,
        String apellido,
        String numeroDocumento
) {
}
