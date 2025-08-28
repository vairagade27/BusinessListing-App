package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Order;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_Id(Long userId);   // navigates into user.id
    List<Order> findBySeller_Id(Long sellerId); // navigates into seller.id
}

