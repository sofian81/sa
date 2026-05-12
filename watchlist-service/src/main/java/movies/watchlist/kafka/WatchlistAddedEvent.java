package movies.watchlist.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WatchlistAddedEvent {
    private Long userId;
    private Long movieId;
    private String addedAt;
}
