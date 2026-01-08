package com.example.OpenEducation.security;

import com.example.OpenEducation.model.Sage;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;


public class CustomUserDetails implements UserDetails {

    private final Sage sage;


    public CustomUserDetails(Sage sage) {
        this.sage = sage;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Assign roles as authorities (SimpleGrantedAuthority requires role names prefixed with 'ROLE_')
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + sage.getRole().toString()));
    }

    @Override
    public String getPassword() {
        return sage.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return sage.getIdentity();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;  // You can add custom logic here based on your needs (e.g., expiry check)
    }

    @Override
    public boolean isAccountNonLocked() {
        return !sage.isDeleted();  // Account is locked if the user is marked as deleted
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;  // You can add custom logic here for credential expiry (e.g., password expiration)
    }

    @Override
    public boolean isEnabled() {
        return !sage.isDeleted();  // If the user is marked as deleted, they are not enabled
    }

    public Sage getSage() {
        return sage;
    }
}
