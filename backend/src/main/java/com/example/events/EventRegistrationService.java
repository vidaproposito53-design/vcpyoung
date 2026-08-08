package com.example.events;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventRegistrationService {
    private final EventRegistrationRepository repository;
    private final PaymentClient paymentClient;

    public EventRegistrationService(EventRegistrationRepository repository, PaymentClient paymentClient) {
        this.repository = repository;
        this.paymentClient = paymentClient;
    }

    @Transactional
    public EventRegistrationResponse register(RegistrationRequest request) {
        EventRegistration registration = new EventRegistration();
        registration.setNombre(request.nombre());
        registration.setApellido(request.apellido());
        registration.setNumeroDocumento(request.numeroDocumento());
        registration.setPaymentStatus("PENDING");

        EventRegistration saved = repository.save(registration);

        PaymentResponse paymentResponse = paymentClient.simulatePayment(new PaymentRequest(
                saved.getId(),
                saved.getNombre(),
                saved.getApellido(),
                saved.getNumeroDocumento()
        ));

        saved.setPaymentStatus(paymentResponse != null ? paymentResponse.status() : "UNKNOWN");
        EventRegistration updated = repository.save(saved);
        return EventRegistrationResponse.from(updated);
    }
}
