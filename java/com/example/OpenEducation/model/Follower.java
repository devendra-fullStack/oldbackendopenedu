package com.example.OpenEducation.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "followers", uniqueConstraints = @UniqueConstraint(columnNames = {"follower_id", "following_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Follower {

    @EmbeddedId
    private FollowerId id;

    public Follower(String followerId, String followingId) {
        this.id = new FollowerId(followerId, followingId);
    }
}
