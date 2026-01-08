package com.example.OpenEducation.controller;

import com.example.OpenEducation.model.RegisterRequest;
import com.example.OpenEducation.model.Sage;
import com.example.OpenEducation.model.dto.LoginResponseJwt;
import com.example.OpenEducation.model.dto.LoginUser;
import com.example.OpenEducation.security.CustomUserDetails;
import com.example.OpenEducation.service.SageService;
import com.example.OpenEducation.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final SageService sageService;
    private final JwtUtil jwtUtils;
    private final PasswordEncoder passwordEncoder;


    public AuthController(SageService sageService, JwtUtil jwtUtils, PasswordEncoder passwordEncoder) {
        this.sageService = sageService;
        this.jwtUtils = jwtUtils;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Register a new Sage
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (request.password == null || request.password.isEmpty()) {
            return ResponseEntity.badRequest().body("{\"error\": \"Password cannot be empty.\"}");
        }

        if (sageService.existsByIdentity(request.identity)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("{\"error\": \"Identity already in use.\"}");
        }

        if (sageService.existsByEmail(request.email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("{\"error\": \"Email is already registered.\"}");
        }

        if (sageService.existsByPhoneNumber(request.phoneNumber)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("{\"error\": \"Phone number is already registered.\"}");
        }

        Sage sage = new Sage();
        sage.setIdentity(request.identity);
        sage.setProfileName(request.profileName);
        sage.setPasswordHash(request.password); // Hash in service layer
        sage.setEmail(request.email);
        sage.setCountry(request.country);
        sage.setPhoneNumber(request.phoneNumber);
        sage.setBio(request.bio);

        Sage savedSage = sageService.registerNewSage(sage);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedSage);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginUser loginUser) {
        String identity = loginUser.getIdentity();
        String password = loginUser.getPassword();

        logger.info("Login attempt for identity: {}", identity);

        Optional<Sage> userOptional = sageService.getSageByIdentifier(identity);

        if (userOptional.isEmpty() || !passwordEncoder.matches(password, userOptional.get().getPasswordHash())) {
            logger.warn("Login failed for identity: {}", identity);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String jwt = jwtUtils.generateToken(userOptional.get().getIdentity());
        LoginResponseJwt resp=new LoginResponseJwt(jwt);
        logger.info("Login successful for identity: {}", identity);
        return ResponseEntity.ok(resp);
    }


    // 3. Refresh JWT Token
    @PostMapping("/refresh-token")
    public ResponseEntity<String> refreshJwt(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // Forbidden
        }

        String refreshToken = authHeader.substring(7); // Remove "Bearer " prefix
        String username = jwtUtils.extractUsername(refreshToken);

        Optional<Sage> userOptional = sageService.getSageByIdentifier(username);
        if (userOptional.isEmpty() || !jwtUtils.validateToken(refreshToken, new CustomUserDetails(userOptional.get()))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        String newJwt = jwtUtils.generateToken(username);
        return ResponseEntity.ok(newJwt);
    }
}
