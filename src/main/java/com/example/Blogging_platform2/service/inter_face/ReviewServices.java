package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.Review;

import java.util.List;

public interface ReviewServices {

    public List<Review> getReviewsByPost(int postId) ;
    public Review getReview(int id) ;
    public Review createReview(Review review);
    public boolean deleteReview(int id);














}
