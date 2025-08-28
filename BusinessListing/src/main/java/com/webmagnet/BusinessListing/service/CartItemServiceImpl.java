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
public class CartItemServiceImpl implements CartItemService{
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;


    @Override
    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws Exception {
        CartItem item=findCartItemById(id);
        User cartItemUser=item.getCart().getUser();
        if (cartItemUser.getId().equals(userId)){
            item.setQuantity(cartItem.getQuantity());
            item.setMrpPrice(item.getQuantity()*item.getProduct().getMrpPrice());
            item.setSellingPrice(item.getSellingPrice());
            return  cartItemRepository.save(item);
        }
        throw  new Exception("You Can't Update a This CartItem");
    }

    @Override
    public void removeCartitem(Long userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        Cart cart = cartItem.getCart();

        // Ensure this cart belongs to the user
        if (!cart.getUser().getId().equals(userId)) {
            throw new RuntimeException("Cart item does not belong to the user");
        }

        // Remove from cart
        cart.getCartItems().remove(cartItem);
        cartItemRepository.delete(cartItem);

        // Recalculate totals
        int totalMrp = 0;
        int totalSelling = 0;
        int totalItems = 0;

        for (CartItem item : cart.getCartItems()) {
            totalMrp += item.getMrpPrice();
            totalSelling += item.getSellingPrice();
            totalItems += item.getQuantity();
        }

        cart.setTotalMrpPrice(totalMrp);
        cart.setTotalSellingPrice(totalSelling);
        cart.setTotalItem(totalItems);
//        cart.setDiscount(calculatePercentage(totalMrp, totalSelling));

        cartRepository.save(cart);
    }

    @Override
    public CartItem findCartItemById(Long id) {
        return cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
    }

}
