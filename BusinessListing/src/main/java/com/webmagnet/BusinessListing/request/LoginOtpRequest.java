package com.webmagnet.BusinessListing.request;

import com.webmagnet.BusinessListing.domain.USER_ROLE;
import lombok.Data;

@Data
public class LoginOtpRequest {
    private String email;
   private String otp;
   private USER_ROLE role;
}
