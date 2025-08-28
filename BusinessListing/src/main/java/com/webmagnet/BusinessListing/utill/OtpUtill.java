package com.webmagnet.BusinessListing.utill;

import java.util.Random;

public class OtpUtill {


    public  static String genreateOtp(){
        int otpLength=6;
        Random random=new Random();
        StringBuilder otp=new StringBuilder(otpLength);
        for (int i=0;i<otpLength;i++){
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }
}
