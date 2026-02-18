package com.adamant.shop.infrastructure.rest;

import java.math.BigDecimal;
import java.util.Set;

public record TrackRequest(
        String title,
        String description,
        BigDecimal price,
        String currency,
        Long durationSeconds,
        Set<String> tags
) {}
