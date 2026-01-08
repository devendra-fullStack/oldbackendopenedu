package com.example.OpenEducation.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import jakarta.annotation.PostConstruct;

@Component
//@PropertySource("classpath:application.properties")
public class JwtUtil {

    @Value("${jwt.secret.value}")
    private String secretKey;


//    @Value("${jwt.secret}")  // Inject secret key from application.properties
//    private String secretKey;

    @PostConstruct
    public void init() {
        System.out.println("Secret Key: " + secretKey);
    }


    // Convert Base64-encoded secret key into a SecretKey object
    private SecretKey getSigningKey() {
        System.out.println(secretKey);
        byte[] keyBytes = Decoders.BASE64.decode(secretKey); // Decode Base64 key
        return Keys.hmacShaKeyFor(keyBytes); // Generate SecretKey
    }

    // Generate JWT token with default claims
    public String generateToken(String username) {
        return generateToken(new HashMap<>(), username);
    }

    // Generate JWT token with additional claims
    public String generateToken(Map<String, Object> claims, String username) {
        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 60 minutes
                .signWith(getSigningKey(), Jwts.SIG.HS256) // ✅ Correct signing method
                .compact();
    }

    // Extract username from JWT
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Extract expiration date from JWT
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Extract a specific claim from JWT
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // ✅ CORRECTED: Extract claims from JWT token using `Jwts.parser()`
    private Claims extractAllClaims(String token) {
        return Jwts.parser()  // ✅ Correct method for JJWT 0.12.6
                .verifyWith(getSigningKey())  // ✅ Fix: Ensure SecretKey is used
                .build()
                .parseSignedClaims(token) // ✅ Fix: Correct parsing method
                .getPayload(); // ✅ Fix: Use `getPayload()`
    }

    // Validate JWT token
    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Check if token is expired
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
}
