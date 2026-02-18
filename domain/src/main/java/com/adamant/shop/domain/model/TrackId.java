package com.adamant.shop.domain.model;

import java.util.UUID;

public record TrackId(UUID value) {
    public static TrackId generate() {
        return new TrackId(UUID.randomUUID());
    }

    public static TrackId of(UUID value) {
        return new TrackId(value);
    }
}
