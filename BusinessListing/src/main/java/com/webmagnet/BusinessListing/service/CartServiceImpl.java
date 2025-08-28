package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.CartItem;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.repository.CartItemRepository;
import com.webmagnet.BusinessListing.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem addCartItem(User user, Product product, String size, int quantity) {
        Cart cart = findUserCart(user);
        CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);

        if (isPresent == null) {
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setSize(size);

            // set prices
            cartItem.setMrpPrice(product.getMrpPrice() * quantity);
            cartItem.setSellingPrice(product.getSellingPrice() * quantity);

            cartItem.setCart(cart);
            cart.getCartItems().add(cartItem);

            return cartItemRepository.save(cartItem);
        } else {
            // update existing item
            isPresent.setQuantity(isPresent.getQuantity() + quantity);

            // recalc prices
            isPresent.setMrpPrice(product.getMrpPrice() * isPresent.getQuantity());
            isPresent.setSellingPrice(product.getSellingPrice() * isPresent.getQuantity());

            return cartItemRepository.save(isPresent);
        }
    }

    @Override
    public Cart findUserCart(User user) {
        Cart cart=cartRepository.findByUserId(user.getId());
        int totalPrice=0;
        int totalDiscountPrice=0;
        int totalItem=0;
        for (CartItem cartItem :cart.getCartItems()) {

          totalPrice +=cartItem.getMrpPrice();
          totalDiscountPrice +=cartItem.getSellingPrice();
          totalItem=cartItem.getQuantity();


        }

        cart.setTotalMrpPrice(totalPrice);
        cart.setTotalItem(totalItem);
        cart.setTotalSellingPrice(totalDiscountPrice);
        cart.setDiscount(calculatePercentage(totalPrice,totalDiscountPrice));
        cart.setTotalItem(totalItem);
        return null;
    }

    private int calculatePercentage(int mrpPrice, int sellingPrice) {
        if (mrpPrice <= 0) return 0;
        double discount = mrpPrice - sellingPrice;
        return (int) ((discount / mrpPrice) * 100);
    }
}
