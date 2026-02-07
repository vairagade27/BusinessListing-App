package com.webmagnet.BusinessListing.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor   // ✅ THIS FIXES THE ERROR
@Builder
public class ProductResponse {

    private Long id;
    private String title;
    private String description;

    private int mrpPrice;
    private int sellingPrice;
    private int discountPercentage;

    private String color;
    private List<String> images;

    private String categoryId;
    private String sellerName;
}
