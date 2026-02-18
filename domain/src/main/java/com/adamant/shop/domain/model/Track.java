package com.adamant.shop.domain.model;

import javax.money.MonetaryAmount;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;

public record Track(
        TrackId id,
        String title,
        String description,
        TrackStatus status,
        MonetaryAmount price,
        String storageKey,
        Duration duration,
        Set<String> tags,
        Instant createdAt,
        Instant updatedAt
) {
    public boolean isAvailableForPurchase() {
        return status instanceof TrackStatus.Published && price != null;
    }

    public Track publish() {
        return new Track(id, title, description,
                new TrackStatus.Published(Instant.now()),
                price, storageKey, duration, tags, createdAt, Instant.now());
    }

    public Track archive(String reason) {
        return new Track(id, title, description,
                new TrackStatus.Archived(Instant.now(), reason),
                price, storageKey, duration, tags, createdAt, Instant.now());
    }
}
