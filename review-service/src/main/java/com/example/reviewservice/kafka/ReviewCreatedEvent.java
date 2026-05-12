package com.example.reviewservice.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewCreatedEvent {
    private Long reviewId;
    private Long userId;
    private Long movieId;
    private String reviewText;
    private String createdAt;
}
