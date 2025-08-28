package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.domain.AccountStatus;
import com.webmagnet.BusinessListing.exceptions.SellerException;
import com.webmagnet.BusinessListing.model.Seller;

import java.util.List;

public interface SellerService {

    Seller getSellerProfile(String jwt) throws Exception;
    Seller createSeller(Seller seller) throws Exception;
    Seller getSellerById(Long id) throws Exception;
    Seller getSellerByEmail(String email) throws Exception;
   List <Seller> getAllSellers(AccountStatus status);

   Seller updateSeller(long id ,Seller seller) throws Exception;
   Seller verifyEmail(String email ,String otp) throws Exception;
   void deleteSeller(long id) throws Exception;
   Seller updateSellerAccountStatus(Long sellerId,AccountStatus status) throws Exception;

}
