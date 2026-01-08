package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Downvote;
import com.example.OpenEducation.model.VoteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DownvoteRepository extends JpaRepository<Downvote, VoteId> {

    // Check if a user has already downvoted a post
    boolean existsById(VoteId id);

    // Count total downvotes for an aphorism
    long countByIdAphorismId(Long aphorismId);

    // Delete a downvote (for undoing downvote)
    void deleteById(VoteId id);
}
