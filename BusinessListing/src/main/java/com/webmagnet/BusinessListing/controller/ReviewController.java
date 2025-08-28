package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Review;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.request.CreateReviewRequest;
import com.webmagnet.BusinessListing.response.ApiResponse;
import com.webmagnet.BusinessListing.service.ProductService;
import com.webmagnet.BusinessListing.service.ReviewService;
import com.webmagnet.BusinessListing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    private final UserService userService;
    private final ProductService productService;
    @GetMapping("/product/{productId}/reviews")
    public ResponseEntity<List<Review>> getReviewByProductId(@PathVariable Long productId){
        List<Review> reviews=reviewService.getReviewByProductId(productId);
        return ResponseEntity.ok(reviews);
    }
    @PostMapping("/product/{productId}/reviews")
    public ResponseEntity<Review> writeReview(@RequestBody CreateReviewRequest request,
                                              @PathVariable Long productId ,
                                              @RequestHeader("Authorization") String jwt) throws Exception {
        User user=userService.findByJwtToken(jwt);
        Product product=productService.findProductById(productId);
        Review review=reviewService.creatReview(request,user,product);


        return ResponseEntity.ok(review);
    }
    @PatchMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> updateReview(@RequestBody CreateReviewRequest request,
                                               @PathVariable Long reviewId ,
                                               @RequestHeader("Authorization") String jwt) throws Exception {
        User user=userService.findByJwtToken(jwt);
        Review review=reviewService.updateReview(reviewId,request.getReviewText(),request.getReviwRating(),user.getId());
        return ResponseEntity.ok(review);

    }
    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long reviewId,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {
        User user=userService.findByJwtToken(jwt);
        reviewService.deleteReview(reviewId,user.getId());
        ApiResponse response=new ApiResponse();
        response.setMessage("Review Deleted Sucessfully");
        return ResponseEntity.ok(response);

    }


}
