package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    // find cart by user
    Optional<Cart> findByUser(User user);

    // if you want to check existence
    boolean existsByUser(User user);

    Cart findByUserId(Long id);
}
