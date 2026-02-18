package com.adamant.shop.application.usecase;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;
import com.adamant.shop.domain.model.TrackStatus;
import com.adamant.shop.domain.port.in.CreateTrackCommand;
import com.adamant.shop.domain.port.in.TrackUseCase;
import com.adamant.shop.domain.port.out.TrackRepository;

import java.time.Instant;
import java.util.Collection;
import java.util.NoSuchElementException;

public class TrackService implements TrackUseCase {

    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @Override
    public Track create(CreateTrackCommand command) {
        var track = new Track(
                TrackId.generate(),
                command.title(),
                command.description(),
                new TrackStatus.Draft(),
                command.price(),
                command.storageKey(),
                command.duration(),
                command.tags(),
                Instant.now(),
                Instant.now()
        );

        return trackRepository.save(track);
    }

    @Override
    public Track publish(TrackId id) {
        var track = trackRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Track not found: " + id.value()));

        var published = track.publish();

        return trackRepository.save(published);
    }

    @Override
    public Track archive(TrackId id, String reason) {
        var track = trackRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Track not found: " + id.value()));

        return trackRepository.save(track.archive(reason));
    }

    @Override
    public Track findById(TrackId id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Track not found: " + id.value()));
    }

    @Override
    public Collection<Track> findAll() {
        return trackRepository.findAll();
    }
}
