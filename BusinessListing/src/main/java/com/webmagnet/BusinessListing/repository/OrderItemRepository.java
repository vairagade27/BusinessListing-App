package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.CartItem;
import com.webmagnet.BusinessListing.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
