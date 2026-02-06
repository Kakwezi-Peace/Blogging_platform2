package com.example.Blogging_platform2.service.prod;

import com.example.Blogging_platform2.exception.ReviewNotFoundException;
import com.example.Blogging_platform2.model.Review;
import com.example.Blogging_platform2.repository.ReviewRepository;
import com.example.Blogging_platform2.service.inter_face.ReviewServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Profile("prod")
public class ReviewProdService implements ReviewServices {

    private final ReviewRepository repo;

    public ReviewProdService(ReviewRepository repo) {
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
}
