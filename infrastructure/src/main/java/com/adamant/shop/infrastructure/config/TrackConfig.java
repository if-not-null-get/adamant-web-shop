package com.adamant.shop.infrastructure.config;

import com.adamant.shop.application.usecase.TrackService;
import com.adamant.shop.domain.port.in.TrackUseCase;
import com.adamant.shop.domain.port.out.TrackRepository;
import com.adamant.shop.infrastructure.persistence.TrackJpaRepository;
import com.adamant.shop.infrastructure.persistence.TrackRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TrackConfig {

    @Bean
    public TrackUseCase trackUseCase(TrackRepository trackRepository) {
        return new TrackService(trackRepository);
    }

    @Bean
    public TrackRepository trackRepository(TrackJpaRepository jpaRepository) {
        return new TrackRepositoryAdapter(jpaRepository);
    }
}
