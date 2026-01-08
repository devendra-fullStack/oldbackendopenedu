package com.example.OpenEducation.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "upvotes")
public class Upvote {

    @EmbeddedId
    private VoteId id;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Constructors
    public Upvote() {}

    public Upvote(VoteId id) {
        this.id = id;
    }

    // Getters
    public VoteId getId() {
        return id;
    }

    public Long getAphorismId() {
        return id.getAphorismId();  // Use from embedded ID
    }

    public String getSageId() {
        return id.getSageId();  // Use from embedded ID
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
