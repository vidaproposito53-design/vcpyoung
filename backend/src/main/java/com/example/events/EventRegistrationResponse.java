package com.example.events;

public record EventRegistrationResponse(
        Long id,
        String nombre,
        String apellido,
        String numeroDocumento,
        String paymentStatus
) {
    public static EventRegistrationResponse from(EventRegistration registration) {
        return new EventRegistrationResponse(
                registration.getId(),
                registration.getNombre(),
                registration.getApellido(),
                registration.getNumeroDocumento(),
                registration.getPaymentStatus()
        );
    }
}
