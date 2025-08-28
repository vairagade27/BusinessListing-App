package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.exceptions.ProductException;
import com.webmagnet.BusinessListing.model.Category;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.repository.CategoryRepository;
import com.webmagnet.BusinessListing.repository.ProductRepository;
import com.webmagnet.BusinessListing.response.CreateProductRequest;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Product createProduct(CreateProductRequest req, Seller seller) {

        // ✅ Handle Category Level 1
        Category category1 = categoryRepository.findByCategoryId(req.getCategory());
        if (category1 == null ) {
            Category category = new Category();
            category.setCategoryId(req.getCategory());
            category.setLevel(1);
            category1 = categoryRepository.save(category);
        }


        Category category2 = categoryRepository.findByCategoryId(req.getCategory1());
        if (category2 == null ) {
            Category category = new Category();
            category.setCategoryId(req.getCategory1());
            category.setLevel(2);
            category.setParentCategory(category1);
            category2 = categoryRepository.save(category);
        }

        // ✅ Handle Category Level 3 (final assigned category)
        Category category3 = categoryRepository.findByCategoryId(req.getCategory2());
        if (category3 == null ) {
            Category category = new Category();
            category.setCategoryId(req.getCategory2());
            category.setLevel(3);
            category.setParentCategory(category2);
            category3 = categoryRepository.save(category);
        }

        // ✅ Calculate discount %
        int discountPercentage = calculatePercentage(req.getMrpPrice(), req.getSellingPrice());

        // ✅ Build product
        Product product = new Product();
        product.setSeller(seller);
        product.setCategory(category3);
        product.setDescription(req.getDescription());
        product.setCreatedAt(LocalDateTime.now());
        product.setTitle(req.getTitle());
        product.setSellingPrice(req.getSellingPrice());
        product.setImages(req.getImages());
        product.setMrpPrice(req.getMrpPrice());
        product.setDiscountPercentage(discountPercentage);
        product.setColor(req.getColor());

        return productRepository.save(product);
    }

    private int calculatePercentage(int mrpPrice, int sellingPrice) {
        if (mrpPrice <= 0) return 0;
        double discount = mrpPrice - sellingPrice;
        return (int) ((discount / mrpPrice) * 100);
    }

    @Override
    public void deleteProduct(Long productId) throws ProductException {
        Product product = findProductById(productId);
        productRepository.delete(product);
    }

    @Override
    public Product updateProduct(Long productId, Product product) throws ProductException {
        findProductById(productId);
        product.setId(productId);
        return productRepository.save(product);
    }

    @Override
    public Product findProductById(Long productId) throws ProductException {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductException("Product Id not found " + productId));
    }

    @Override
    public List<Product> searchProduct(String query) {
        return productRepository.findAll((root, cq, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (query != null && !query.isEmpty()) {
                String likeQuery = "%" + query.toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("title")), likeQuery)); // ✅ fixed
                predicates.add(cb.like(cb.lower(root.get("description")), likeQuery));
                predicates.add(cb.like(cb.lower(root.get("color")), likeQuery));
            }
            return cb.or(predicates.toArray(new Predicate[0]));
        });
    }

    @Override
    public Page<Product> getAllProducts(String category, String brand, String color, String size,
                                        Integer minPrice, Integer maxPrice,
                                        String sort, String stock,
                                        Integer pageNumber, Integer pageSize) {

        Specification<Product> specification = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (category != null && !category.isEmpty()) {
                Join<Product, Category> categoryJoin = root.join("category");
                predicates.add(cb.equal(categoryJoin.get("categoryId"), category));
            }
            if (color != null && !color.isEmpty()) {
                predicates.add(cb.equal(root.get("color"), color));
            }
            if (size != null && !size.isEmpty()) {
                predicates.add(cb.isMember(size, root.get("sizes")));
            }
            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("sellingPrice"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("sellingPrice"), maxPrice));
            }
            if (stock != null && !stock.isEmpty()) {
                if (stock.equalsIgnoreCase("in")) {
                    predicates.add(cb.greaterThan(root.get("numRating"), 0));
                } else if (stock.equalsIgnoreCase("out")) {
                    predicates.add(cb.equal(root.get("numRating"), 0));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        // Sorting
        Sort sortOrder = Sort.unsorted();
        if (sort != null) {
            switch (sort.toLowerCase()) {
                case "priceasc" -> sortOrder = Sort.by(Sort.Direction.ASC, "sellingPrice");
                case "pricedesc" -> sortOrder = Sort.by(Sort.Direction.DESC, "sellingPrice");
                case "newest" -> sortOrder = Sort.by(Sort.Direction.DESC, "createdAt");
            }
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortOrder);
        return productRepository.findAll(specification, pageable);
    }

    @Override
    public List<Product> getProductBySellerId(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }
}
