package com.example.OpenEducation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "aphorisms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Aphorism {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String sageId; // Sage identity of the user who created the post

    @Column(nullable = false)
    private Long questionId; // Reference to the associated question

    @ManyToMany
    @JoinTable(
            name = "aphorism_tags",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_name")
    )
    private Set<Tag> tags; // Tags for exam, topic, subject, etc.

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private int upvoteCount = 0;

    @Column(nullable = false)
    private int downvoteCount = 0;

    @Column(nullable = false)
    private int reportCount = 0;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
