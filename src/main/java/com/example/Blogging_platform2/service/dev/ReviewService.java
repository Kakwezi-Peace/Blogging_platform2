package com.example.Blogging_platform2.service.dev;

import com.example.Blogging_platform2.exception.ReviewNotFoundException;
import com.example.Blogging_platform2.model.Review;
import com.example.Blogging_platform2.repository.ReviewRepository;
import com.example.Blogging_platform2.service.inter_face.ReviewServices;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Profile("dev")
public class ReviewService implements ReviewServices {

    private final ReviewRepository repo;

    public ReviewService(ReviewRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Review> getReviewsByPost(int postId) {
        return repo.findAllByPostId(postId);
    }

    @Override
    public Review getReview(int id) {
        Review review = repo.findById(id);
        if (review == null) {
            throw new ReviewNotFoundException("Review with ID " + id + " not found");
        }
        return review;
    }

    @Override
    public Review createReview(Review review) {
        review.setCreatedAt(LocalDateTime.now());
        return repo.save(review);
    }

    @Override
    public boolean deleteReview(int id) {
        return repo.delete(id) > 0;
    }

    public Review updateReview(int id,
                               @Min(value = 1, message = "Rating must be at least 1")
                               @Max(value = 5, message = "Rating must be at most 5") Integer rating,
                               @NotBlank(message = "Comment cannot be empty") String comment) {
        Review review = getReview(id); // fetch existing review
        if (review == null) {
            throw new ReviewNotFoundException("Review with ID " + id + " not found");
        }

        // Update fields
        review.setRating(rating);
        review.setComment(comment);

        // Save and return updated review
        return repo.save(review);
    }
}
