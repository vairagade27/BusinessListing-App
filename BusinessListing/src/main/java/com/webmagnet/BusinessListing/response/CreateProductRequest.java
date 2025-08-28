package com.webmagnet.BusinessListing.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;
@Data
public class CreateProductRequest {

        @NotBlank
        private String title;

        @NotBlank
        private String description;

        @Positive
        private int mrpPrice;

        @Positive
        private int sellingPrice;

        private String color;
        private List<String> images;

        private String category;
        private String category1;
        private String category2;

        private String size;
    }



