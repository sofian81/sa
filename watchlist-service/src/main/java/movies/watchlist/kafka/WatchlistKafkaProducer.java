package movies.watchlist.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class WatchlistKafkaProducer {

    private static final String TOPIC = "watchlist.movie.added";

    private final KafkaTemplate<String, WatchlistAddedEvent> kafkaTemplate;

    public void sendWatchlistAddedEvent(WatchlistAddedEvent event) {
        log.info("Publishing WatchlistAddedEvent for userId={} movieId={}", event.getUserId(), event.getMovieId());
        kafkaTemplate.send(TOPIC, String.valueOf(event.getUserId()), event);
    }
}
