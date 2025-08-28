package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.User;

public interface UserService {

     User findByJwtToken(String jwt) throws Exception;
     User findByEmail(String email) throws Exception;


}
