package com.example.OpenEducation.controller;

import com.example.OpenEducation.service.FollowerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/followers")
public class FollowerController {

    private final FollowerService followerService;

    @Autowired
    public FollowerController(FollowerService followerService) {
        this.followerService = followerService;
    }

    @PostMapping("/follow")
    public ResponseEntity<String> follow(@RequestParam String followingId) {
        // Get the currently authenticated user's identity (followerId)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String followerId = authentication.getName(); // Assuming the identity is stored in 'username'

        // Call the service layer to perform the follow action
        followerService.follow(followerId, followingId);
        return ResponseEntity.ok("Followed successfully.");
    }

    @DeleteMapping("/unfollow")
    public ResponseEntity<String> unfollow(@RequestParam String followingId) {
        // Get the currently authenticated user's identity (followerId)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String followerId = authentication.getName(); // Assuming the identity is stored in 'username'

        // Call the service layer to perform the unfollow action
        followerService.unfollow(followerId, followingId);
        return ResponseEntity.ok("Unfollowed successfully.");
    }

    @GetMapping("/isFollowing")
    public ResponseEntity<Boolean> isFollowing(@RequestParam String followingId) {
        // Get the currently authenticated user's identity (followerId)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String followerId = authentication.getName(); // Assuming the identity is stored in 'username'

        // Check if the current user is following the given followingId
        return ResponseEntity.ok(followerService.isFollowing(followerId, followingId));
    }
}

