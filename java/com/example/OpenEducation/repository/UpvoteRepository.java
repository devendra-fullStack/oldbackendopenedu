package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Upvote;
import com.example.OpenEducation.model.VoteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UpvoteRepository extends JpaRepository<Upvote, VoteId> {

    // Check if a user has already upvoted a post
    boolean existsById(VoteId id);

    // Count total upvotes for an aphorism
    long countByIdAphorismId(Long aphorismId);

    // Delete an upvote (for undoing upvote)
    void deleteById(VoteId id);
}
