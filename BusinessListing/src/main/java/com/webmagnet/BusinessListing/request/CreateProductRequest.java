package com.webmagnet.BusinessListing.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProductRequest {

        // 🔥 CATEGORY IDS (IMPORTANT)
        private String category;     // Level 1
        private String category1;    // Level 2
        private String category2;    // Level 3

        private String title;
        private String description;

        private int mrpPrice;
        private int sellingPrice;

        private String color;

        // 🔥 MULTIPLE IMAGES
        private List<MultipartFile> images;
}
