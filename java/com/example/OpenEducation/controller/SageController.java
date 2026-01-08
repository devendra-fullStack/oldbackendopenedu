package com.example.OpenEducation.controller;

import com.example.OpenEducation.model.Sage;
import com.example.OpenEducation.service.SageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/sages")
public class SageController {

    private final SageService sageService;

    public SageController(SageService sageService) {
        this.sageService = sageService;
    }

    /**
     * Get a list of Sages filtered by profile name (partial match)
     */
    @GetMapping("/search")
    public ResponseEntity<List<Sage>> searchSagesByProfileName(@RequestParam String profileName) {
        List<Sage> sages = sageService.findByProfileNameContaining(profileName);
        return sages.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(sages);
    }

    /**
     * Get details of a Sage by identity
     */
    @GetMapping("/{identity}")
    public ResponseEntity<?> getSageByIdentity(@PathVariable String identity) {
        Optional<Sage> sage = sageService.getSageByIdentifier(identity);

        if (sage.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Sage not found"));  // Return JSON response
        }

        return ResponseEntity.ok(sage.get());
    }




    /**
     * Update Sage details (only the authenticated user can update their own details)
     */
    @PutMapping("/{identity}")
    public ResponseEntity<?> updateSage(@PathVariable String identity, @RequestBody Sage updatedSage) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUserIdentity = authentication.getName();  // Assuming the identity is the username

        if (!identity.equals(loggedInUserIdentity)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("{\"error\": \"You can only modify your own details.\"}");
        }

        Optional<Sage> existingSage = sageService.getSageByIdentifier(identity);
        if (existingSage.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\": \"User not found.\"}");
        }

        // Update allowed fields only
        Sage sageToUpdate = existingSage.get();
        sageToUpdate.setProfileName(updatedSage.getProfileName());
        sageToUpdate.setEmail(updatedSage.getEmail());
        sageToUpdate.setPhoneNumber(updatedSage.getPhoneNumber());
        sageToUpdate.setCountry(updatedSage.getCountry());
        sageToUpdate.setBio(updatedSage.getBio());

        Sage savedSage = sageService.updateSage(sageToUpdate);


        return ResponseEntity.ok(savedSage);
    }
}
