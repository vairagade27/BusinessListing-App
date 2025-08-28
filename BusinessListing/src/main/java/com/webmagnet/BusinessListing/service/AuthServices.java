package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.request.LoginRequest;
import com.webmagnet.BusinessListing.response.AuthResponse;
import com.webmagnet.BusinessListing.response.SignupRequest;

public interface AuthServices{
    void sentLoginOtp(String email , USER_ROLE role) throws Exception;
    String createUser(SignupRequest req) throws Exception;

    AuthResponse signing(LoginRequest request);
}
