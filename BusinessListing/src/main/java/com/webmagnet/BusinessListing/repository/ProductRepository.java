package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    List<Product> findBySellerId(Long id);

    List<Product> findByCategory_Id(Long categoryId);

    // 🔹 Removed "description" from here (CLOB issue)
    // Description search will be handled in Specification inside service
}
