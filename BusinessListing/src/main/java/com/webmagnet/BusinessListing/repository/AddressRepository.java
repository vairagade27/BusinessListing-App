package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
