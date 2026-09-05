package com.ecommerce.project.service;

import com.ecommerce.project.model.Review;

import java.util.List;

public interface ReviewService {

    Review addReview(Long userId,Long productId,Review review);

    List<Review> getReviewsByProductId(Long productId);

    List<Review> getReviewsByUser(Long userId);

    void deleteReview(Long reviewId);
}
