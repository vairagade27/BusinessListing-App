package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.request.CreateProductRequest;
import com.webmagnet.BusinessListing.service.ProductService;
import com.webmagnet.BusinessListing.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sellers/product")
@CrossOrigin(origins = "http://localhost:5173") // ✅ VERY IMPORTANT
public class SellerProductController {

    private final SellerService sellerService;
    private final ProductService productService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Product> createProduct(
            @RequestHeader("Authorization") String jwt,

            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("mrpPrice") int mrpPrice,
            @RequestParam("sellingPrice") int sellingPrice,
            @RequestParam("color") String color,

            @RequestParam("category") Long category,
            @RequestParam(value = "category1", required = false) Long category1,
            @RequestParam(value = "category2", required = false) Long category2,

            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) throws Exception {

        Seller seller = sellerService.getSellerProfile(jwt);

        CreateProductRequest request = new CreateProductRequest();
        request.setTitle(title);
        request.setDescription(description);
        request.setMrpPrice(mrpPrice);
        request.setSellingPrice(sellingPrice);
        request.setColor(color);
        request.setCategory(category.toString());
        request.setCategory1(category1 != null ? category1.toString() : null);
        request.setCategory2(category2 != null ? category2.toString() : null);
        request.setImages(images);

        Product product = productService.createProduct(request, seller);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
}
