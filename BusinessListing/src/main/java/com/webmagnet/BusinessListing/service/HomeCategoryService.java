package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.HomeCategory;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Category;

import java.util.List;

public interface HomeCategoryService {

    HomeCategory createHomeCategory(HomeCategory homeCategory);

    List<HomeCategory> createCategories(List<HomeCategory> homeCategories);

    HomeCategory updateHomeCategory(HomeCategory homeCategory, Long id);

    // returns all home categories
    List<HomeCategory> getAllHomeCategories();

    // returns all categories from category table
    List<Category> getAllCategories();
}
