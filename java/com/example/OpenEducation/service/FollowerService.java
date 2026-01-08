package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Follower;
import com.example.OpenEducation.model.FollowerId;
import com.example.OpenEducation.model.Sage;
import com.example.OpenEducation.repository.FollowerRepository;
import com.example.OpenEducation.repository.SageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FollowerService {

    private final FollowerRepository followerRepository;
    private final SageRepository sageRepository;

    @Autowired
    public FollowerService(FollowerRepository followerRepository, SageRepository sageRepository) {
        this.followerRepository = followerRepository;
        this.sageRepository = sageRepository;
    }

    /** FOLLOW A USER **/
    @Transactional
    public void follow(String followerId, String followingId) {
        if (followerId.equals(followingId)) {
            throw new IllegalArgumentException("A user cannot follow themselves.");
        }

        Optional<Sage> followerOpt = sageRepository.findById(followerId);
        Optional<Sage> followingOpt = sageRepository.findById(followingId);

        if (followerOpt.isEmpty() || followingOpt.isEmpty()) {
            throw new IllegalArgumentException("Follower or Following user not found.");
        }

        Sage follower = followerOpt.get();
        Sage following = followingOpt.get();
        FollowerId id = new FollowerId(followerId, followingId);

        if (!followerRepository.existsById(id)) {
            followerRepository.save(new Follower(id));

            // Update counts
            follower.setFollowingCount(follower.getFollowingCount() + 1);
            following.setFollowerCount(following.getFollowerCount() + 1);

            sageRepository.save(follower);
            sageRepository.save(following);
        }
    }

    /** UNFOLLOW A USER **/
    @Transactional
    public void unfollow(String followerId, String followingId) {
        FollowerId id = new FollowerId(followerId, followingId);

        if (followerRepository.existsById(id)) {
            followerRepository.deleteById(id);

            Optional<Sage> followerOpt = sageRepository.findById(followerId);
            Optional<Sage> followingOpt = sageRepository.findById(followingId);

            if (followerOpt.isPresent() && followingOpt.isPresent()) {
                Sage follower = followerOpt.get();
                Sage following = followingOpt.get();

                // Decrease counts safely
                follower.setFollowingCount(Math.max(0, follower.getFollowingCount() - 1));
                following.setFollowerCount(Math.max(0, following.getFollowerCount() - 1));

                sageRepository.save(follower);
                sageRepository.save(following);
            }
        }
    }

    /** CHECK IF FOLLOWER-FOLLOWING RELATIONSHIP EXISTS **/
    public boolean isFollowing(String followerId, String followingId) {
        return followerRepository.existsById(new FollowerId(followerId, followingId));
    }
}
