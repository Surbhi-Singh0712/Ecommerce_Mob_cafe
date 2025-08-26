package com.mobileCafe.service;

import com.mobileCafe.model.Product;
import com.mobileCafe.model.Review;
import com.mobileCafe.model.User;
import com.mobileCafe.request.CreateReviewRequest;

import java.util.List;

public interface ReviewService {
    Review createReview( CreateReviewRequest req,
                         User user,
                         Product product);

    List<Review> getReviewsByProductId(Long productId);

    Review updateReview(Long reviewId,
                        String reviewText,
                        double rating,
                        Long userId) throws Exception;
    Review getReviewById(Long reviewId) throws Exception;

    void deleteReview(Long reviewId, Long userId) throws Exception;

}
