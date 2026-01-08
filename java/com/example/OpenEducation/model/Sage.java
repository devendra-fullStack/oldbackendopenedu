package com.example.OpenEducation.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sages", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "phoneNumber")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Sage {

    @Id
    private String identity;  // Unique by default (Primary Key)

    private String profileName;

    @Column(nullable = false)
    private String passwordHash;

    @Column(unique = true, nullable = false)
    private String email;  // Unique email

    private String country;

    @Column(unique = true, nullable = false)
    private String phoneNumber;  // Unique phone number

    private LocalDateTime createdAt;
    private String bio;
    private boolean isDeleted=false;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    private int followerCount = 0;
    private int followingCount = 0;

    @Builder
    public Sage(String identity, String profileName, String passwordHash,
                String email, String country, String phoneNumber, String bio) {
        this.identity = identity;
        this.profileName = profileName;
        this.passwordHash = passwordHash;
        this.email = email;
        this.country = country;
        this.phoneNumber = phoneNumber;
        this.createdAt = LocalDateTime.now();
        this.bio = bio;
        this.isDeleted = false;
        this.role = Role.USER;
        this.followerCount = 0;
        this.followingCount = 0;
    }

    public enum Role {
        USER,
        ADMIN
    }
}
