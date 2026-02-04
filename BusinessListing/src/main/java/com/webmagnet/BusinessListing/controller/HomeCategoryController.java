package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.model.Home;
import com.webmagnet.BusinessListing.model.HomeCategory;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.service.HomeCategoryService;
import com.webmagnet.BusinessListing.service.HomeService;
import com.webmagnet.BusinessListing.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashSet;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class HomeCategoryController {
    private final HomeCategoryService homeCategoryService;
    private final HomeService homeService;
    private final ProductService productService;

    @PostMapping("/home/category")
    public ResponseEntity<Home> createHomeCategories(
            @RequestBody List<HomeCategory> homeCategories
            ){
        List<HomeCategory> categories =homeCategoryService.createCategories(homeCategories);
        Home home=homeService.createHomePageData(categories);
        return new ResponseEntity<>(home, HttpStatus.ACCEPTED);
    }


    @GetMapping("admin/home/category")
    public ResponseEntity<List<HomeCategory>> getHomeCategory(){
        List<HomeCategory> categories=homeCategoryService.getAllHomeCategories();
        return ResponseEntity.ok(categories);
    }
    @PatchMapping("admin/home-category/{id}")
    public ResponseEntity<HomeCategory>updateHomeCategory(
            @PathVariable Long id,
            @RequestBody HomeCategory homeCategory
    ){
        HomeCategory updateHomeCategory=homeCategoryService.updateHomeCategory(homeCategory,id);
        return ResponseEntity.ok(updateHomeCategory);
    }
}
