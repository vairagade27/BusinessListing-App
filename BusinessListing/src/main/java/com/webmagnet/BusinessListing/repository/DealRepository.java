package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealRepository extends JpaRepository<Deal,Long> {
}
