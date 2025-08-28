package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.domain.AccountStatus;
import com.webmagnet.BusinessListing.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository  extends JpaRepository<Seller ,Long> {
    Seller findByEmail(String email);

    Seller findByEmailIgnoreCase(String email);
    List<Seller> findByAccountStatus(AccountStatus status);
}
