package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.repository.SellerRepository;
import com.webmagnet.BusinessListing.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomeUserServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;

    private static final String SELLER_PREFIX = "seller_";

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (username.startsWith(SELLER_PREFIX)) {
            String actualUsername = username.substring(SELLER_PREFIX.length());
            Seller seller = sellerRepository.findByEmail(actualUsername);

            if (seller != null) {
                return buildUserDetails(seller.getEmail(), seller.getPassword(), seller.getRole());
            } else {
                throw new UsernameNotFoundException("Seller not found with email: " + actualUsername);
            }
        } else {
            User user = userRepository.findByEmail(username);

            if (user != null) {
                return buildUserDetails(user.getEmail(), user.getPassword(), user.getRole());
            } else {
                throw new UsernameNotFoundException("User not found with email: " + username);
            }
        }
    }

    private UserDetails buildUserDetails(String email, String password, USER_ROLE role) {
        if (role == null) role = USER_ROLE.ROLE_CUSTOMER; // default role
        List<GrantedAuthority> authorityList = new ArrayList<>();
        authorityList.add(new SimpleGrantedAuthority(role.toString()));
        return new org.springframework.security.core.userdetails.User(email, password, authorityList);
    }
}
