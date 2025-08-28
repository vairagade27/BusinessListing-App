package com.webmagnet.BusinessListing.repository;

import com.webmagnet.BusinessListing.model.VerifiactionCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerifiactionCodeRepository extends JpaRepository<VerifiactionCode,Long> {
   VerifiactionCode findByEmail(String email);
   VerifiactionCode findByOtp(String otp);
}
