package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Review;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.repository.ReviewRepository;
import com.webmagnet.BusinessListing.request.CreateReviewRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService{
    private final ReviewRepository reviewRepository;


    @Override
    public Review creatReview(CreateReviewRequest request, User user
            , Product product) {
        Review review=new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setReviewText(request.getReviewText());
        review.setRating(request.getReviwRating());
        review.setProductImages(request.getProductImages());
        product.getReviews().add(review);
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    @Override
    public Review updateReview(Long reviewId, String reviewText, double rating, Long userId) throws Exception {
        Review review=getReviewById(reviewId);
        if (review.getUser().getId().equals(userId)){
            review.setReviewText(reviewText);
            review.setRating(rating);
            return  reviewRepository.save(review);
        }
     throw  new Exception("You can't Edit Review");
    }

    @Override
    public void deleteReview(Long reviewId, Long userid) throws Exception {
            Review review=getReviewById(reviewId);
        if (review.getUser().getId().equals(userid)) {

            throw new Exception("You Can't Delete this review");

        }
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review Not Found"));
    }


}
