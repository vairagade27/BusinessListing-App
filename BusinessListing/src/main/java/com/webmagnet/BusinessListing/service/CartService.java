package com.webmagnet.BusinessListing.service;


import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.CartItem;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.User;

public interface CartService {
    public CartItem addCartItem(User user , Product product ,String size ,int quantity);
    public Cart findUserCart(User user);
}
