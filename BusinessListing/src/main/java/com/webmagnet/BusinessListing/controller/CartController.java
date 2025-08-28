package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.exceptions.ProductException;
import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.CartItem;
import com.webmagnet.BusinessListing.model.Product;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.request.AddItemRequest;
import com.webmagnet.BusinessListing.response.ApiResponse;
import com.webmagnet.BusinessListing.service.CartItemService;
import com.webmagnet.BusinessListing.service.CartService;
import com.webmagnet.BusinessListing.service.ProductService;
import com.webmagnet.BusinessListing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;
    private final CartItemService cartItemService;
    private final UserService userService;
    private final ProductService productService;


    @GetMapping
    public ResponseEntity<Cart> findUserHandler(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findByJwtToken(jwt);
        Cart cart = cartService.findUserCart(user);
        return ResponseEntity.ok(cart);
    }
    @PutMapping("/add")
    public ResponseEntity<CartItem> addItemToCart(@RequestBody AddItemRequest request ,
                                                  @RequestHeader("Authorization") String jwt) throws Exception {
        User user=userService.findByJwtToken(jwt);
        Product product=productService.findProductById(request.getProductId());
        CartItem item = cartService.addCartItem(user, product, request.getSize(), request.getQuantity());
        ApiResponse apiResponse=new ApiResponse();
        apiResponse.setMessage("Item Added To Cart Succesfully");
        return  new ResponseEntity<>(item,HttpStatus.ACCEPTED);

    }
@DeleteMapping("/item/{cartItemId} ")
public ResponseEntity<ApiResponse> deleteItemFromCart(@PathVariable Long cartItemId, @RequestHeader("Authorization") String jwt) throws Exception{
        User user=userService.findByJwtToken(jwt);
        cartItemService.removeCartitem(user.getId(), cartItemId);
        ApiResponse response=new ApiResponse();
        response.setMessage("Item remove Suceessfully");
        return new ResponseEntity<ApiResponse>(response,HttpStatus.ACCEPTED);
}
    @PutMapping("/{cartItemId}")
    public ResponseEntity<CartItem> updateCartItemHandler(
            @PathVariable Long cartItemId,
            @RequestBody CartItem cartItem,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // Get the logged-in user from JWT
        User user = userService.findByJwtToken(jwt);

        CartItem updatedCartItem = null;
        if (cartItem.getQuantity() > 0) {
            updatedCartItem = cartItemService.updateCartItem(user.getId(), cartItemId, cartItem);
        }

        return new ResponseEntity<>(updatedCartItem, HttpStatus.ACCEPTED);

    }

}
