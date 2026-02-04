package com.webmagnet.BusinessListing.config;

public class JWT_CONSTANT {

        // ✅ Minimum 32 characters required for HS256
        public static final String SECRET_KEY =
                "mySuperSecretKeyForJwtGeneration1234567890!@#";

        // Standard JWT header
        public static final String JWT_HEADER = "Authorization";

        // Optional but RECOMMENDED
        public static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000; // 1 day
}
