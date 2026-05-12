package movies.watchlist.services;

import movies.watchlist.models.entity.Watchlist;
import movies.watchlist.repository.WatchlistRepository;
import movies.watchlist.kafka.WatchlistAddedEvent;
import movies.watchlist.kafka.WatchlistKafkaProducer;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final WatchlistKafkaProducer kafkaProducer;

    public Watchlist addToWatchlist(Watchlist item) {
        Watchlist saved = watchlistRepository.save(item);

        // ── Publish Kafka event ──
        WatchlistAddedEvent event = new WatchlistAddedEvent(
                saved.getUserId(),
                saved.getMovieId(),
                LocalDateTime.now().toString()
        );
        kafkaProducer.sendWatchlistAddedEvent(event);

        return saved;
    }

    public List<Watchlist> getUserWatchlist(Long userId) {
        return watchlistRepository.findByUserId(userId);
    }

    public void removeFromWatchlist(Long watchlistId) {
        watchlistRepository.deleteById(watchlistId);
    }
}