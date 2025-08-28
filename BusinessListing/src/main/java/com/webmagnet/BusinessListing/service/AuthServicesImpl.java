package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.config.JwtProvider;
import com.webmagnet.BusinessListing.domain.USER_ROLE;
import com.webmagnet.BusinessListing.model.Cart;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.model.User;
import com.webmagnet.BusinessListing.model.VerifiactionCode;
import com.webmagnet.BusinessListing.repository.CartRepository;
import com.webmagnet.BusinessListing.repository.SellerRepository;
import com.webmagnet.BusinessListing.repository.UserRepository;
import com.webmagnet.BusinessListing.repository.VerifiactionCodeRepository;
import com.webmagnet.BusinessListing.request.LoginRequest;
import com.webmagnet.BusinessListing.response.AuthResponse;
import com.webmagnet.BusinessListing.response.SignupRequest;
import com.webmagnet.BusinessListing.utill.OtpUtill;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AuthServicesImpl implements AuthServices {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CartRepository cartRepository;
    private final VerifiactionCodeRepository verifiactionCodeRepository;
    private final EmailService emailService;
    private final CustomeUserServiceImpl customeUserService;
    private final SellerRepository sellerRepository;

    private static final String SIGNIN_PREFIX = "signin_";
    private static final String SELLER_PREFIX = "seller_";
    @Override
    public void sentLoginOtp(String email, USER_ROLE role) throws Exception {
        String SIGNING_PREFIX = "signing_"; // include underscore

        // ✅ Strip "signing_" only if present
        if (email.startsWith(SIGNING_PREFIX)) {
            email = email.substring(SIGNING_PREFIX.length());
        }

        if (role.equals(USER_ROLE.ROLE_SELLER)) {
            Seller seller = sellerRepository.findByEmail(email);
            if (seller == null) {
                throw new Exception("Seller not exist with provided email");
            }
        } else {
            User user = userRepository.findByEmail(email);
            if (user == null) {
                throw new Exception("User not exist with provided email");
            }
        }

        // Remove old OTP if exists
        VerifiactionCode existing = verifiactionCodeRepository.findByEmail(email);
        if (existing != null) {
            verifiactionCodeRepository.delete(existing);
        }

        // Generate and save new OTP
        String otp = OtpUtill.genreateOtp();
        VerifiactionCode verifiactionCode = new VerifiactionCode();
        verifiactionCode.setOtp(otp);
        verifiactionCode.setEmail(email);
        verifiactionCodeRepository.save(verifiactionCode);

        // Send via email
        String subject = "Go India Login/Signup OTP";
        String text = "Your Login/Signup OTP is: " + otp;
        emailService.sendVerficationOtpEmail(email, otp, subject, text);
    }

    @Override
    public String createUser(SignupRequest req) throws Exception {
        VerifiactionCode verifiactionCode = verifiactionCodeRepository.findByEmail(req.getEmail());

        if (verifiactionCode == null || !verifiactionCode.getOtp().equals(req.getOtp())) {
            throw new Exception("Wrong OTP...");
        }

        if (userRepository.findByEmail(req.getEmail()) != null) {
            throw new Exception("User already exists with email: " + req.getEmail());
        }

        User createdUser = new User();
        createdUser.setEmail(req.getEmail());
        createdUser.setFullName(req.getFullName());
        createdUser.setRole(USER_ROLE.ROLE_CUSTOMER);
        createdUser.setMobile("897654322");
        createdUser.setPassword(passwordEncoder.encode(req.getOtp()));

        User savedUser = userRepository.save(createdUser);

        Cart cart = new Cart();
        cart.setUser(savedUser);
        cartRepository.save(cart);

        verifiactionCodeRepository.delete(verifiactionCode);

        List<GrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority(USER_ROLE.ROLE_CUSTOMER.toString()));
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(req.getEmail(), null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return jwtProvider.generateToken(authentication);
    }

    @Override
    public AuthResponse signing(LoginRequest request) {
        String username = request.getEmail();
        String otp = request.getOtp();

        Authentication authentication = authenticate(username, otp);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(token);
        authResponse.setMessage("Login success");

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String roleName = authorities.isEmpty() ? null : authorities.iterator().next().getAuthority();
        authResponse.setRole(USER_ROLE.valueOf(roleName));

        return authResponse;
    }

    private Authentication authenticate(String username, String otp) {
        String originalUsername = username;

        // Handle seller prefix before loading user
        if (username.startsWith(SELLER_PREFIX)) {
            username = username.substring(SELLER_PREFIX.length());
        }

        UserDetails userDetails = customeUserService.loadUserByUsername(originalUsername);
        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username");
        }

        // OTP check should use the real email (without seller_ prefix)
        VerifiactionCode verifiactionCode = verifiactionCodeRepository.findByEmail(username);
        if (verifiactionCode == null || !verifiactionCode.getOtp().equals(otp)) {
            throw new BadCredentialsException("Wrong OTP");
        }

        verifiactionCodeRepository.delete(verifiactionCode);

        return new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
        );
    }
}
