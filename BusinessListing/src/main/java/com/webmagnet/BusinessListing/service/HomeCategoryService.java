package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.HomeCategory;

import java.util.List;

public interface HomeCategoryService {

    HomeCategory createHomeCategory(HomeCategory homeCategory);
    List<HomeCategory> createCategories(List<HomeCategory> homeCategories);
    HomeCategory updateHomeCategory(HomeCategory homeCategory,Long id);
    List<HomeCategory> getAllHomeCategories();
}
