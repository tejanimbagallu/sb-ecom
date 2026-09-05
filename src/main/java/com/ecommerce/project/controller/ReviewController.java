package com.ecommerce.project.controller;

import com.ecommerce.project.model.Review;
import com.ecommerce.project.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/public/users/{userId}/products/{productId}/reviews")
    public Review addReview(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestBody Review review
    ) {
        return reviewService.addReview(userId,productId,review);
    }

    @GetMapping("/public/products/{productId}/reviews")
    public ResponseEntity<List<Review>> getReviewsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(
                reviewService.getReviewsByProductId(productId)
        );
    }

    @GetMapping("/public/users/{userId}/reviews")
    public ResponseEntity<List<Review>> getReviewsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(
                reviewService.getReviewsByUser(userId)
        );
    }


    @DeleteMapping("/public/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.ok("Review deleted Successfully");
    }
}
