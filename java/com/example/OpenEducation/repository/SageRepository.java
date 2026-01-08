package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Sage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SageRepository extends JpaRepository<Sage, String> {

    // Find a single Sage by identity, email, or phone number (since these are unique)
    @Query("SELECT s FROM Sage s WHERE s.identity = :identifier OR s.email = :identifier OR s.phoneNumber = :identifier")
    Optional<Sage> findByIdentifier(String identifier);
    List<Sage> findByProfileNameContainingIgnoreCase(String profileName);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
}
