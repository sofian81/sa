package com.movies.movies.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReviewEventConsumer {

    @KafkaListener(
            topics = "review.created",
            groupId = "movies-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleReviewCreated(ReviewCreatedEvent event) {
        log.info("[KAFKA] New review {} for movie {} by user {}",
                event.getReviewId(), event.getMovieId(), event.getUserId());
        // TODO: recompute average rating, invalidate cache, notify subscribers, etc.
    }
}
