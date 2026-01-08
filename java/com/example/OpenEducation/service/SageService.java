package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Sage;
import com.example.OpenEducation.repository.SageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SageService {

    private final SageRepository sageRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Autowired
    public SageService(SageRepository sageRepository) {
        this.sageRepository = sageRepository;
    }

    public Optional<Sage> getSageByIdentifier(String identifier) {
        return sageRepository.findByIdentifier(identifier);
    }

    public List<Sage> findByProfileNameContaining(String profileName) {
        return sageRepository.findByProfileNameContainingIgnoreCase(profileName);
    }

    @Transactional
    public Sage registerNewSage(Sage sage) {
        if (sageRepository.existsById(sage.getIdentity())) {
            throw new IllegalStateException("Identity already in use.");
        }
        sage.setPasswordHash(encoder.encode(sage.getPasswordHash()));
        sage.setCreatedAt(LocalDateTime.now());
        sage.setRole(Sage.Role.USER);
        return sageRepository.save(sage);
    }

    // ✅ Extracted password checking logic
    public boolean passwordMatches(String rawPassword, Sage sage) {
        return encoder.matches(rawPassword, sage.getPasswordHash());
    }

    public boolean existsByIdentity(String identity) {
        return sageRepository.findById(identity).isPresent();
    }

    public boolean existsByEmail(String email) {
        return sageRepository.existsByEmail(email);
    }

    public boolean existsByPhoneNumber(String phoneNumber) {
        return sageRepository.existsByPhoneNumber(phoneNumber);
    }

    public Sage updateSage(Sage sageToUpdate) {
       return sageRepository.save(sageToUpdate);
    }
}
