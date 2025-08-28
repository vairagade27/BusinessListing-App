package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemService{
    CartItem updateCartItem(Long userId ,Long id,CartItem cartItem) throws Exception;
    void removeCartitem(Long userId,Long cartItemId);
    CartItem findCartItemById(Long id);

}
