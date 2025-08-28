package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Review;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.request.CreateReviewRequest;

import java.util.List;

public interface ReviewService {


    Review creatReview(CreateReviewRequest request, User user
            , Product product);

    List<Review> getReviewByProductId(Long productId);
    Review updateReview(Long reviewId ,String reviewText ,double rating ,Long userId) throws Exception;
    void  deleteReview(Long reviewId, Long userid) throws Exception;
    Review getReviewById(Long reviewId);
}
