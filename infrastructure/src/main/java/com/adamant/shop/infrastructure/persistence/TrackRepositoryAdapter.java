package com.adamant.shop.infrastructure.persistence;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;
import com.adamant.shop.domain.port.out.TrackRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TrackRepositoryAdapter implements TrackRepository {

    private final TrackJpaRepository jpaRepository;

    public TrackRepositoryAdapter(TrackJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Track save(Track track) {
        var entity = TrackMapper.toEntity(track);
        var saved = jpaRepository.save(entity);

        return TrackMapper.toDomain(saved);
    }

    @Override
    public Optional<Track> findById(TrackId id) {
        return jpaRepository
                .findById(id.value())
                .map(TrackMapper::toDomain);
    }

    @Override
    public List<Track> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(TrackMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(TrackId id) {
        jpaRepository.deleteById(id.value());
    }
}
