package com.adamant.shop.infrastructure.persistence;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;
import com.adamant.shop.domain.model.TrackStatus;

import javax.money.Monetary;
import java.math.BigDecimal;
import java.time.Duration;

public class TrackMapper {

    public static TrackEntity toEntity(Track track) {
        var entity = new TrackEntity();

        entity.setId(track.id().value());
        entity.setTitle(track.title());
        entity.setDescription(track.description());
        entity.setStorageKey(track.storageKey());
        entity.setDurationSeconds(track.duration().toSeconds());
        entity.setTags(track.tags());
        entity.setCreatedAt(track.createdAt());
        entity.setUpdatedAt(track.updatedAt());

        if (track.price() != null) {
            entity.setPrice(BigDecimal.valueOf(track.price().getNumber().doubleValueExact()));
            entity.setCurrency(track.price().getCurrency().getCurrencyCode());
        }

        switch (track.status()) {
            case TrackStatus.Draft d -> entity.setStatus(TrackEntity.TrackStatusType.DRAFT);
            case TrackStatus.Published p -> {
                entity.setStatus(TrackEntity.TrackStatusType.PUBLISHED);
                entity.setPublishedAt(p.publishedAt());
            }
            case TrackStatus.Archived a -> {
                entity.setStatus(TrackEntity.TrackStatusType.ARCHIVED);
                entity.setArchivedAt(a.archivedAt());
                entity.setArchiveReason(a.reason());
            }
        }

        return entity;
    }

    public static Track toDomain(TrackEntity entity) {
        var status = switch (entity.getStatus()) {
            case DRAFT -> new TrackStatus.Draft();
            case PUBLISHED -> new TrackStatus.Published(entity.getPublishedAt());
            case ARCHIVED -> new TrackStatus.Archived(entity.getArchivedAt(), entity.getArchiveReason());
        };

        var price = entity.getPrice() != null
                ? Monetary.getDefaultAmountFactory()
                .setCurrency(entity.getCurrency())
                .setNumber(entity.getPrice())
                .create()
                : null;

        return new Track(
                TrackId.of(entity.getId()),
                entity.getTitle(),
                entity.getDescription(),
                status,
                price,
                entity.getStorageKey(),
                Duration.ofSeconds(entity.getDurationSeconds()),
                entity.getTags(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
