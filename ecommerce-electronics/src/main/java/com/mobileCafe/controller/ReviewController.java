package com.mobileCafe.controller;

import com.mobileCafe.exception.ProductException;
import com.mobileCafe.model.Product;
import com.mobileCafe.model.Review;
import com.mobileCafe.model.User;
import com.mobileCafe.request.CreateReviewRequest;
import com.mobileCafe.response.ApiResponse;
import com.mobileCafe.service.ProductService;
import com.mobileCafe.service.ReviewService;
import com.mobileCafe.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewController {

        private final ReviewService reviewService;
        private final UserService userService;
        private final ProductService productService;

        @GetMapping("/products/{productId}/reviews")
        public ResponseEntity<List<Review>> getReviewsByProductId(
                @PathVariable Long productId) {

            List<Review> reviews = reviewService.getReviewsByProductId(productId);
            return ResponseEntity.ok(reviews);

        }

        @PostMapping("/products/{productId}/reviews")
        public ResponseEntity<Review> writeReview(
                @RequestBody CreateReviewRequest req,
                @PathVariable Long productId,
                @RequestHeader("Authorization") String jwt) throws Exception, ProductException {

            User user = userService.findUserByJwtToken(jwt);
            Product product = productService.findProductById(productId);

            Review review = reviewService.createReview(
                    req, user, product
            );
            return ResponseEntity.ok(review);

        }

        @PatchMapping("/reviews/{reviewId}")
        public ResponseEntity<Review> updateReview(
                @RequestBody CreateReviewRequest req,
                @PathVariable Long reviewId,
                @RequestHeader("Authorization") String jwt)
                throws  Exception {

            User user = userService.findUserByJwtToken(jwt);

            Review review = reviewService.updateReview(
                    reviewId,
                    req.getReviewText(),
                    req.getReviewRating(),
                    user.getId()
            );
            return ResponseEntity.ok(review);

        }

        @DeleteMapping("/reviews/{reviewId}")
        public ResponseEntity<ApiResponse> deleteReview(
                @PathVariable Long reviewId,
                @RequestHeader("Authorization") String jwt) throws  Exception {

            User user = userService.findUserByJwtToken(jwt);

            reviewService.deleteReview(reviewId, user.getId());
            ApiResponse res = new ApiResponse();
            res.setMessage("Review deleted successfully");

            return ResponseEntity.ok(res);

        }
}
