package com.example.OpenEducation.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "downvotes")
public class Downvote {

    // Getters
    @EmbeddedId
    private VoteId id;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Constructors
    public Downvote() {}

    public Downvote(VoteId id) {
        this.id = id;
    }

}
