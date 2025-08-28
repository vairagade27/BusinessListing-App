package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.domain.OrderStatus;
import com.webmagnet.BusinessListing.model.Address;
import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.Order;
import com.webmagnet.BusinessListing.model.User;

import java.util.List;
import java.util.Set;

public interface OrderService {
    Set<Order> createOrder(User user, Address shipnhAddress , Cart cart);
    Order findOrderById(Long id);
    List<Order> userOrderHistory(Long userId);
    List<Order> sellerOrder(Long sellerId);
    Order updateOrderStatus(Long orderId, OrderStatus orderStatus);
    Order cancleOrder(Long orderId,User user);
}
