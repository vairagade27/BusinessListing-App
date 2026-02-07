package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.config.JwtProvider;
import com.webmagnet.BusinessListing.domain.AccountStatus;
import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.exceptions.SellerException;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.model.VerifiactionCode;
import com.webmagnet.BusinessListing.repository.VerifiactionCodeRepository;
import com.webmagnet.BusinessListing.request.LoginRequest;
import com.webmagnet.BusinessListing.response.ApiResponse;
import com.webmagnet.BusinessListing.response.AuthResponse;
import com.webmagnet.BusinessListing.service.AuthServices;
import com.webmagnet.BusinessListing.service.EmailService;
import com.webmagnet.BusinessListing.service.SellerService;
import com.webmagnet.BusinessListing.utill.OtpUtill;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;
    private final VerifiactionCodeRepository verifiactionCodeRepository;
    private final AuthServices authServices;
    private final EmailService emailService;
    private final JwtProvider jwtProvider;

    // ✅ Send OTP for seller login
    @PostMapping("/send/login-otp")
    public ResponseEntity<ApiResponse> sendOtpHandler(@RequestBody VerifiactionCode request) throws Exception {
        authServices.sentLoginOtp(request.getEmail(), USER_ROLE.ROLE_SELLER);
        ApiResponse response = new ApiResponse();
        response.setMessage("OTP sent successfully");
        return ResponseEntity.ok(response);
    }

    // ✅ Login seller with OTP
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginSeller(@RequestBody LoginRequest req) {
        // Add seller_ prefix (service will handle stripping for OTP validation)
        req.setEmail("seller_" + req.getEmail());
        AuthResponse authResponse = authServices.signing(req);
        return ResponseEntity.ok(authResponse);
    }

    // ✅ Verify seller email (after signup)
    @PatchMapping("/verify/{otp}")
    public ResponseEntity<Seller> verifySellerEmail(@PathVariable String otp) throws Exception {
        VerifiactionCode verifiactionCode = verifiactionCodeRepository.findByOtp(otp);
        if (verifiactionCode == null || !verifiactionCode.getOtp().equals(otp)) {
            throw new Exception("Wrong OTP");
        }
        Seller seller = sellerService.verifyEmail(verifiactionCode.getEmail(), otp);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    // ✅ Create seller account + send email verification OTP
    @PostMapping
    public ResponseEntity<Seller> createSeller(@RequestBody Seller seller) throws Exception {
        Seller savedSeller = sellerService.createSeller(seller);

        String otp = OtpUtill.genreateOtp();
        VerifiactionCode verifiactionCode = new VerifiactionCode();
        verifiactionCode.setOtp(otp);
        verifiactionCode.setEmail(seller.getEmail());
        verifiactionCodeRepository.save(verifiactionCode);

        String subject = "Go India Email Verification Code";
        String frontendUrl = "http://localhost:3000/verify-seller/";
        String text = "Welcome to Go India, verify your account using this link: " + frontendUrl + otp;
        emailService.sendVerficationOtpEmail(seller.getEmail(), otp, subject, text);

        return new ResponseEntity<>(savedSeller, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable Long id) throws Exception {
        Seller seller = sellerService.getSellerById(id);
        if (seller == null) {
            throw new SellerException("Seller not found with id: " + id);
        }
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping("/profile")
    public ResponseEntity<Seller> getSellerByJwt(@RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Seller>> getAllSellers(@RequestParam(required = false) AccountStatus status) {
        List<Seller> sellers = sellerService.getAllSellers(status);
        return ResponseEntity.ok(sellers);
    }

    @PatchMapping
    public ResponseEntity<Seller> updateSeller(
            @RequestHeader("Authorization") String jwt,
            @RequestBody Seller seller) throws Exception {
        Seller profile = sellerService.getSellerProfile(jwt);
        Seller updatedSeller = sellerService.updateSeller(profile.getId(), seller);
        return ResponseEntity.ok(updatedSeller);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable Long id) throws Exception {
        sellerService.deleteSeller(id);
        return ResponseEntity.noContent().build();
    }
}
