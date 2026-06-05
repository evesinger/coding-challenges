package com.example.challenge.webhooks;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.time.OffsetDateTime;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record PaymentEvent(
        String eventId,
        String type,
        OffsetDateTime createdAt,
        EventData data
){}

