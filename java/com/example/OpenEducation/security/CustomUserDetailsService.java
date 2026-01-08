package com.example.OpenEducation.security;

import com.example.OpenEducation.model.Sage;
import com.example.OpenEducation.repository.SageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final SageRepository sageRepository;

    @Autowired
    public CustomUserDetailsService(SageRepository sageRepository) {
        this.sageRepository = sageRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Sage> sage = sageRepository.findById(username);

        if (sage.isEmpty()) {
            throw (new UsernameNotFoundException("User not found"));}

            return new CustomUserDetails(sage.get());

    }}
