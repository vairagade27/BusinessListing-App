package com.webmagnet.BusinessListing.request;

import lombok.Data;

import java.util.List;
@Data
public class CreateReviewRequest {
    private String reviewText;
    private double reviwRating;
    private List<String> productImages;
}
