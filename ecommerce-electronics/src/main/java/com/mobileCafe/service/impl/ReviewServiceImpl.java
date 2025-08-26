package com.mobileCafe.service.impl;


import com.mobileCafe.model.Product;
import com.mobileCafe.model.Review;
import com.mobileCafe.model.User;
import com.mobileCafe.repository.ReviewRepository;
import com.mobileCafe.request.CreateReviewRequest;
import com.mobileCafe.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

        private final ReviewRepository reviewRepository;


        @Override
        public Review createReview(CreateReviewRequest req,
                                   User user,
                                   Product product) {
            Review newReview = new Review();

            newReview.setReviewText(req.getReviewText());
            newReview.setRating(req.getReviewRating());
            newReview.setProductImages(req.getProductImages());
            newReview.setUser(user);
            newReview.setProduct(product);

            product.getReviews().add(newReview);

            return reviewRepository.save(newReview);
        }

        @Override
        public List<Review> getReviewsByProductId(Long productId) {
            return reviewRepository.findByProductId(productId);
        }


        @Override
        public Review updateReview(Long reviewId,
                                   String reviewText,
                                   double rating,
                                   Long userId) throws Exception {
            Review review=getReviewById(reviewId);

            if(review.getUser().getId().equals(userId)){
            review.setReviewText(reviewText);
            review.setRating(rating);
            return reviewRepository.save(review);
        }
         throw new  Exception("You do not have permission to delete this review");

        }
        @Override
        public void deleteReview(Long reviewId,Long userId) throws  Exception {
            Review review=getReviewById(reviewId);

            if(review.getUser().getId().equals(userId)){
                throw new Exception("You do not have permission to delete this review");
            }
            reviewRepository.delete(review);
        }
        @Override
        public Review getReviewById(Long reviewId) throws Exception {
            return reviewRepository.findById(reviewId).orElseThrow(()->
            new Exception("review not found"));
        }
}
