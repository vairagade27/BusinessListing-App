package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.model.Category;
import com.webmagnet.BusinessListing.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")   // <--- base path
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping                // <--- endpoint
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }
}
