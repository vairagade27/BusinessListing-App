package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.HomeCategory;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Category;
import com.webmagnet.BusinessListing.repository.HomeCategoryRepository;
import com.webmagnet.BusinessListing.repository.CategoryRepository;
import com.webmagnet.BusinessListing.service.HomeCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HomeCategoryServiceImpl implements HomeCategoryService {

    private final HomeCategoryRepository homeCategoryRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public HomeCategory createHomeCategory(HomeCategory homeCategory) {
        return homeCategoryRepository.save(homeCategory);
    }

    @Override
    public List<HomeCategory> createCategories(List<HomeCategory> homeCategories) {
        return homeCategoryRepository.saveAll(homeCategories);
    }

    @Override
    public HomeCategory updateHomeCategory(HomeCategory homeCategory, Long id) {
        homeCategory.setId(id);
        return homeCategoryRepository.save(homeCategory);
    }

    @Override
    public List<HomeCategory> getAllHomeCategories() {
        return homeCategoryRepository.findAll();
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll(); // SELECT * FROM category
    }
}
