package com.adamant.shop.domain.model;

import java.time.Instant;

public sealed interface TrackStatus permits TrackStatus.Draft, TrackStatus.Published, TrackStatus.Archived {
    record Draft() implements TrackStatus {}
    record Published(Instant publishedAt) implements TrackStatus {}
    record Archived(Instant archivedAt, String reason) implements TrackStatus {}
}
