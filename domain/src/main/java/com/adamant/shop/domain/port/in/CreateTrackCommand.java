package com.adamant.shop.domain.port.in;

import javax.money.MonetaryAmount;
import java.time.Duration;
import java.util.Set;

public record CreateTrackCommand(
        String title,
        String description,
        MonetaryAmount price,
        Duration duration,
        Set<String> tags,
        String storageKey
) {}
