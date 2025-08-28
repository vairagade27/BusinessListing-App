package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.model.VerifiactionCode;
import com.webmagnet.BusinessListing.request.LoginOtpRequest;
import com.webmagnet.BusinessListing.request.LoginRequest;
import com.webmagnet.BusinessListing.response.ApiResponse;
import com.webmagnet.BusinessListing.response.AuthResponse;
import com.webmagnet.BusinessListing.response.SignupRequest;
import com.webmagnet.BusinessListing.service.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthServices authServices;

    // Register user with OTP verification
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandler(@RequestBody SignupRequest request) throws Exception {

        String jwt = authServices.createUser(request);

        AuthResponse response = new AuthResponse();
        response.setJwt(jwt);
        response.setMessage("Register Success");
        response.setRole(USER_ROLE.ROLE_CUSTOMER); // Or better: fetch from User object

        return ResponseEntity.ok(response);
    }

    // Send OTP for login/signup
    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse> sendOtpHandler(@RequestBody LoginOtpRequest request) throws Exception {
        authServices.sentLoginOtp(request.getEmail(),request.getRole());
        ApiResponse response = new ApiResponse();
        response.setMessage("OTP sent successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signing")
    public ResponseEntity<AuthResponse> loginHandler(@RequestBody LoginRequest request) throws Exception {
        AuthResponse response= authServices.signing(request);
        return ResponseEntity.ok(response);
    }





}
