package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.exceptions.ProductException;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.request.CreateProductRequest;
import com.webmagnet.BusinessListing.response.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    Product createProduct(CreateProductRequest req, Seller seller);

    void deleteProduct(Long productId) throws ProductException;

    Product updateProduct(Long productId, Product product) throws ProductException;

    Product findProductById(Long productId) throws ProductException;

    List<Product> searchProduct(String query);

    Page<Product> getAllProducts(String category,
                                 String brand,
                                 String color,
                                 String size,
                                 Integer minPrice,
                                 Integer maxPrice,
                                 String sort,
                                 String stock,
                                 Integer pageNumber,
                                 Integer pageSize);
    List<Product> getProductBySellerId(Long sellerId);
    List<ProductResponse> getProductsByCategory(Long categoryId);
}
