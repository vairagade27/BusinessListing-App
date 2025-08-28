package com.webmagnet.BusinessListing.response;

import com.webmagnet.BusinessListing.domain.USER_ROLE;

import lombok.Data;

@Data
public class SignupRequest {
    private String email;
    private String otp;
    private String fullName;
    private USER_ROLE role; // Optional: assign role at signup
}
