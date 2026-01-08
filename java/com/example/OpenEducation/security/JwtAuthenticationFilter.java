package com.example.OpenEducation.security;

import com.example.OpenEducation.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;  // Util class for extracting claims and validating token

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1️⃣ Extract JWT from Authorization header
        String token = getTokenFromRequest(request);

        // 2️⃣ If token exists, validate it and authenticate the user
        if (token != null && jwtUtil.validateToken(token, null)) {

            String username = jwtUtil.extractUsername(token);

            // 3️⃣ If the token is valid, authenticate the user
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(username, null, null);

            // 4️⃣ Set the authentication in the SecurityContext
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        // 5️⃣ Continue the filter chain
        filterChain.doFilter(request, response);
    }

    // Extract the token from the Authorization header (Bearer <JWT_Token>)
    private String getTokenFromRequest(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);  // Return the token without "Bearer "
        }
        return null;
    }

}
