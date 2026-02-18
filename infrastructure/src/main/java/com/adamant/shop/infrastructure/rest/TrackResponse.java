package com.adamant.shop.infrastructure.rest;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record TrackResponse(
        UUID id,
        String title,
        String description,
        String status,
        BigDecimal price,
        String currency,
        Long durationSeconds,
        Set<String> tags,
        Instant createdAt
) {}
