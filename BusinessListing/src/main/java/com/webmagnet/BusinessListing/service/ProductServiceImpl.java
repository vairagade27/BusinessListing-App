package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.exceptions.ProductException;
import com.webmagnet.BusinessListing.model.Category;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.repository.CategoryRepository;
import com.webmagnet.BusinessListing.repository.ProductRepository;
import com.webmagnet.BusinessListing.request.CreateProductRequest;
import com.webmagnet.BusinessListing.response.ProductResponse;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Product createProduct(CreateProductRequest req, Seller seller) {

        // ===== CATEGORY LEVEL 1 =====
        Category category1 = categoryRepository.findByCategoryId(req.getCategory());
        if (category1 == null) {
            Category category = new Category();
            category.setCategoryId(req.getCategory());
            category.setLevel(1);
            category1 = categoryRepository.save(category);
        }

        // ===== CATEGORY LEVEL 2 =====
        Category category2 = null;
        if (req.getCategory1() != null) {
            category2 = categoryRepository.findByCategoryId(req.getCategory1());
            if (category2 == null) {
                Category category = new Category();
                category.setCategoryId(req.getCategory1());
                category.setLevel(2);
                category.setParentCategory(category1);
                category2 = categoryRepository.save(category);
            }
        }

        // ===== CATEGORY LEVEL 3 =====
        Category category3 = categoryRepository.findByCategoryId(req.getCategory());
        if (req.getCategory2() != null) {
            category3 = categoryRepository.findByCategoryId(req.getCategory2());
            if (category3 == null) {
                Category category = new Category();
                category.setCategoryId(req.getCategory2());
                category.setLevel(3);
                category.setParentCategory(category2);
                category3 = categoryRepository.save(category);
            }
        }

        // ===== DISCOUNT =====
        int discountPercentage = calculatePercentage(
                req.getMrpPrice(),
                req.getSellingPrice()
        );

        // ===== IMAGE CONVERSION (IMPORTANT FIX) =====
        List<String> imageUrls = new ArrayList<>();

        if (req.getImages() != null) {
            for (MultipartFile file : req.getImages()) {
                // 👉 For now, store filename
                // (Later you can upload to Cloudinary / S3)
                imageUrls.add(file.getOriginalFilename());
            }
        }

        // ===== PRODUCT BUILD =====
        Product product = new Product();
        product.setSeller(seller);
        product.setCategory(category3);
        product.setTitle(req.getTitle());
        product.setDescription(req.getDescription());
        product.setMrpPrice(req.getMrpPrice());
        product.setSellingPrice(req.getSellingPrice());
        product.setDiscountPercentage(discountPercentage);
        product.setColor(req.getColor());
        product.setImages(imageUrls); // ✅ FIXED
        product.setCreatedAt(LocalDateTime.now());

        return productRepository.save(product);
    }

    private int calculatePercentage(int mrpPrice, int sellingPrice) {
        if (mrpPrice <= 0) return 0;
        return (int) (((mrpPrice - sellingPrice) * 100.0) / mrpPrice);
    }

    // ================= OTHER METHODS (UNCHANGED) =================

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
                String like = "%" + query.toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("title")), like));
                predicates.add(cb.like(cb.lower(root.get("description")), like));
                predicates.add(cb.like(cb.lower(root.get("color")), like));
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
                Join<Product, Category> join = root.join("category");
                predicates.add(cb.equal(join.get("categoryId"), category));
            }
            if (color != null && !color.isEmpty()) {
                predicates.add(cb.equal(root.get("color"), color));
            }
            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("sellingPrice"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("sellingPrice"), maxPrice));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Sort sortOrder = Sort.unsorted();
        if (sort != null) {
            switch (sort.toLowerCase()) {
                case "priceasc" -> sortOrder = Sort.by("sellingPrice").ascending();
                case "pricedesc" -> sortOrder = Sort.by("sellingPrice").descending();
                case "newest" -> sortOrder = Sort.by("createdAt").descending();
            }
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortOrder);
        return productRepository.findAll(specification, pageable);
    }

    @Override
    public List<Product> getProductBySellerId(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }

    @Override
    public List<ProductResponse> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategory_Id(categoryId)
                .stream()
                .map(p -> new ProductResponse(
                        p.getId(),
                        p.getTitle(),
                        p.getDescription(),
                        p.getMrpPrice(),
                        p.getSellingPrice(),
                        p.getDiscountPercentage(),
                        p.getColor(),
                        p.getImages(),
                        p.getCategory() != null ? p.getCategory().getCategoryId() : null,
                        p.getSeller() != null ? p.getSeller().getSellerName() : null
                ))
                .collect(Collectors.toList());
    }
}
