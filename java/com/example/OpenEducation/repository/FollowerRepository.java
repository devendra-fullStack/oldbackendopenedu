package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Follower;
import com.example.OpenEducation.model.FollowerId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowerRepository extends JpaRepository<Follower, FollowerId> {
    boolean existsById(FollowerId id);
    void deleteById(FollowerId id);

}
