package com.example.events;

public record PaymentResponse(
        String status,
        String message,
        String transactionId
) {
}
