package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.config.JwtProvider;
import com.webmagnet.BusinessListing.domain.AccountStatus;
import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.exceptions.SellerException;
import com.webmagnet.BusinessListing.model.Address;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.repository.AddressRepository;
import com.webmagnet.BusinessListing.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService{
    private final SellerRepository sellerRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final AddressRepository addressRepository;
    @Override
    public Seller getSellerProfile(String jwt) throws Exception {
        String email=jwtProvider.getEmailFromJwtToken(jwt);
        return this.getSellerByEmail(email);
    }

    @Override
    public Seller createSeller(Seller seller) throws Exception {
        Seller sellerExist=sellerRepository.findByEmail(seller.getEmail());
        if (sellerExist !=null){
            throw new Exception("Seller already exist,used different email");

        }
        Address saveAffress=addressRepository.save(seller.getPickupAddress());
        Seller newSeller=new Seller();
        newSeller.setPassword(passwordEncoder.encode(seller.getPassword()));
        newSeller.setEmail(seller.getEmail());
        newSeller.setSellerName(seller.getSellerName());
        newSeller.setPickupAddress(seller.getPickupAddress());
        newSeller.setGstin(seller.getGstin());
        newSeller.setRole(USER_ROLE.ROLE_SELLER);
        newSeller.setMobile(seller.getMobile());
        newSeller.setBankDetails(seller.getBankDetails());
        newSeller.setBusinessDetails(seller.getBusinessDetails());

        return sellerRepository.save(newSeller);
    }

    @Override
    public Seller getSellerById(Long id) throws Exception {

        return sellerRepository.findById(id).orElseThrow(()->new Exception("Seller Not Found With This id" +id));
    }

    @Override
    public Seller getSellerByEmail(String email) throws Exception {
        Seller seller=sellerRepository.findByEmail(email);
        if (seller==null){
            throw new Exception("Seller Not found");

        }
        return seller;
    }

    @Override
    public List<Seller> getAllSellers(AccountStatus status) {
        return sellerRepository.findByAccountStatus(status);
    }

    @Override
    public Seller updateSeller(long id, Seller seller) throws Exception {
        Seller existingSeller=this.getSellerById(id);

        if (seller.getSellerName() !=null){
          existingSeller.setSellerName(seller.getSellerName());

        }
        if (seller.getMobile() !=null){
            existingSeller.setMobile(seller.getMobile());
        }
        if (seller.getEmail() !=null){
            existingSeller.setEmail(seller.getEmail());
        }
        if (seller.getBankDetails() !=null && existingSeller.getBusinessDetails().getBusinessName() !=null){
            existingSeller.getBusinessDetails().setBusinessName(seller.getBusinessDetails().getBusinessName());
        }
        if (seller.getBankDetails() != null
                && seller.getBankDetails().getAccountHolderName() !=null
                &&seller.getBankDetails().getIfscCode()!=null
                && seller.getBankDetails().getAccountNumber()!=null){
            existingSeller.getBankDetails().setAccountNumber(seller.getBankDetails().getAccountNumber());
            existingSeller.getBankDetails().setIfscCode(seller.getBankDetails().getIfscCode());

        }

        if (seller.getPickupAddress().getAddress() !=null
        && seller.getPickupAddress().getMobile() !=null
        && seller.getPickupAddress().getCity()!=null
        && seller.getPickupAddress().getState() !=null){
            existingSeller.getPickupAddress().setAddress(seller.getPickupAddress().getAddress());
            existingSeller.getPickupAddress().setCity(seller.getPickupAddress().getCity());
            existingSeller.getPickupAddress().setState(seller.getPickupAddress().getState());
            existingSeller.getPickupAddress().setMobile(seller.getPickupAddress().getMobile());
            existingSeller.getPickupAddress().setPincode(seller.getPickupAddress().getPincode());
        }

        if (seller.getGstin() !=null){
            existingSeller.setGstin(seller.getGstin());
        }
        return sellerRepository.save(existingSeller);
    }

    @Override
    public Seller verifyEmail(String email, String otp) throws Exception {
        Seller seller=getSellerByEmail(email);
        seller.setEmailVerified(true);
        return sellerRepository.save(seller);


    }

    @Override
    public void deleteSeller(long id) throws Exception {
        Seller seller=getSellerById(id);
        sellerRepository.delete(seller);
    }

    @Override
    public Seller updateSellerAccountStatus(Long sellerId, AccountStatus status) throws Exception {
        Seller seller=getSellerById(sellerId);
        seller.setAccountStatus(status);
        return sellerRepository.save(seller);
    }
}
