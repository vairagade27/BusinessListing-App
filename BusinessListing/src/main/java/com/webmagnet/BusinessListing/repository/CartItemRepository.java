package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.CartItem;
import com.webmagnet.BusinessListing.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


    public interface CartItemRepository extends JpaRepository<CartItem, Long> {
        CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);
    }



