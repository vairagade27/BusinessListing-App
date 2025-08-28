package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.HomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeCategoryRepository extends JpaRepository<HomeCategory,Long> {
}
