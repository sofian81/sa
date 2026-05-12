package com.movies.movies.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class WatchlistEventConsumer {

    @KafkaListener(
            topics = "watchlist.movie.added",
            groupId = "movies-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleWatchlistAdded(WatchlistAddedEvent event) {
        log.info("[KAFKA] Movie {} was added to watchlist by user {} at {}",
                event.getMovieId(), event.getUserId(), event.getAddedAt());
        // TODO: update a popularity counter, send a push notification, etc.
    }
}
