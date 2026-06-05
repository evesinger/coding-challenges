package com.example.challenge.webhooks;

import java.time.LocalDateTime;

public record PaymentEventResponse(
        String event_id,
        EventStatus status,
        LocalDateTime timeStamp,
        EventData data
) {
}
