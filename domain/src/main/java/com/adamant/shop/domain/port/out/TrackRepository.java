package com.adamant.shop.domain.port.out;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;

import java.util.List;
import java.util.Optional;

public interface TrackRepository {
    Track save(Track track);
    Optional<Track> findById(TrackId id);
    List<Track> findAll();
    void deleteById(TrackId id);
}
