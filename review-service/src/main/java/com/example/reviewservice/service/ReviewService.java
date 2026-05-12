package com.example.reviewservice.service;

import com.example.reviewservice.dto.ReviewRequest;
import com.example.reviewservice.dto.ReviewResponse;
import com.example.reviewservice.exception.ResourceNotFoundException;
import com.example.reviewservice.kafka.ReviewCreatedEvent;
import com.example.reviewservice.kafka.ReviewKafkaProducer;
import com.example.reviewservice.model.Review;
import com.example.reviewservice.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewKafkaProducer kafkaProducer;

    public ReviewService(ReviewRepository reviewRepository, ReviewKafkaProducer kafkaProducer) {
        this.reviewRepository = reviewRepository;
        this.kafkaProducer = kafkaProducer;
    }

    public ReviewResponse addReview(ReviewRequest request) {
        Review review = Review.builder()
                .userId(request.getUserId())
                .movieId(request.getMovieId())
                .reviewText(request.getReviewText())
                .build();

        Review saved = reviewRepository.save(review);

        // ── Publish Kafka event ──
        ReviewCreatedEvent event = new ReviewCreatedEvent(
                saved.getReviewId(),
                saved.getUserId(),
                saved.getMovieId(),
                saved.getReviewText(),
                LocalDateTime.now().toString()
        );
        kafkaProducer.sendReviewCreatedEvent(event);

        return mapToResponse(saved);
    }

    public List<ReviewResponse> getAllReviews() {
        return reviewRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ReviewResponse> getReviewsByMovieId(Long movieId) {
        return reviewRepository.findByMovieId(movieId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ReviewResponse> getReviewsByUserId(Long userId) {
        return reviewRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ReviewResponse updateReview(Long id, ReviewRequest request) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));

        review.setUserId(request.getUserId());
        review.setMovieId(request.getMovieId());
        review.setReviewText(request.getReviewText());

        return mapToResponse(reviewRepository.save(review));
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    private ReviewResponse mapToResponse(Review review) {
        return ReviewResponse.builder()
                .reviewId(review.getReviewId())
                .userId(review.getUserId())
                .movieId(review.getMovieId())
                .reviewText(review.getReviewText())
                .date(review.getDate())
                .build();
    }
}
