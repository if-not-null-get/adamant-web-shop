package com.adamant.shop.infrastructure.rest;

import com.adamant.shop.domain.model.Track;
import com.adamant.shop.domain.model.TrackId;
import com.adamant.shop.domain.port.in.CreateTrackCommand;
import com.adamant.shop.domain.port.in.TrackUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.money.Monetary;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tracks")
public class TrackController {

    private final TrackUseCase trackUseCase;

    public TrackController(TrackUseCase trackUseCase) {
        this.trackUseCase = trackUseCase;
    }

    @PostMapping
    public ResponseEntity<TrackResponse> create(@RequestBody TrackRequest request) {
        var command = new CreateTrackCommand(
                request.title(),
                request.description(),
                Monetary.getDefaultAmountFactory()
                        .setCurrency(request.currency())
                        .setNumber(request.price())
                        .create(),
                Duration.ofSeconds(request.durationSeconds()),
                request.tags(),
                null
        );

        var track = trackUseCase.create(command);

        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(track));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackResponse> findById(@PathVariable UUID id) {
        var track = trackUseCase.findById(TrackId.of(id));

        return ResponseEntity.ok(toResponse(track));
    }

    @GetMapping
    public ResponseEntity<List<TrackResponse>> findAll() {
        var tracks = trackUseCase.findAll().stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(tracks);
    }

    @PatchMapping("/{id}/publish")
    public ResponseEntity<TrackResponse> publish(@PathVariable UUID id) {
        var track = trackUseCase.publish(TrackId.of(id));

        return ResponseEntity.ok(toResponse(track));
    }

    private TrackResponse toResponse(Track track) {
        var price = track.price() != null
                ? BigDecimal.valueOf(track.price().getNumber().doubleValueExact())
                : null;
        var currency = track.price() != null
                ? track.price().getCurrency().getCurrencyCode()
                : null;

        return new TrackResponse(
                track.id().value(),
                track.title(),
                track.description(),
                track.status().getClass().getSimpleName(),
                price,
                currency,
                track.duration().toSeconds(),
                track.tags(),
                track.createdAt()
        );
    }
}
