package com.adamant.shop.domain.port.in;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;

import java.util.Collection;

public interface TrackUseCase {
    Track create(CreateTrackCommand command);
    Track publish(TrackId id);
    Track archive(TrackId id, String reason);
    Track findById(TrackId id);
    Collection<Track> findAll();
}
