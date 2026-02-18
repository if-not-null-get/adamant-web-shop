package com.adamant.shop.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TrackJpaRepository extends JpaRepository<TrackEntity, UUID> {
}
