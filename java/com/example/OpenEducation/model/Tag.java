package com.example.OpenEducation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tags")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Tag {

    @Id
    @Column(length = 100)
    private String tagName;  // User-defined name, serves as primary key

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private long usageCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TagType tagType;  // Represents the type of tag (EXAM, SUBJECT, TOPIC, DIFFICULTY)

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
