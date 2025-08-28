package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByCategoryId(String categoryId);
}
