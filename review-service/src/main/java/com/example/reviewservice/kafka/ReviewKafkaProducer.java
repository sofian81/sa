package com.example.reviewservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReviewKafkaProducer {

    private static final String TOPIC = "review.created";

    private final KafkaTemplate<String, ReviewCreatedEvent> kafkaTemplate;

    public void sendReviewCreatedEvent(ReviewCreatedEvent event) {
        log.info("Publishing ReviewCreatedEvent reviewId={} movieId={}", event.getReviewId(), event.getMovieId());
        kafkaTemplate.send(TOPIC, String.valueOf(event.getMovieId()), event);
    }
}
