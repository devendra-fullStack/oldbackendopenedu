package com.example.OpenEducation.controller;

import com.example.OpenEducation.service.UpvoteService;
import com.example.OpenEducation.service.DownvoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/votes")
public class VoteController {

    private final UpvoteService upvoteService;
    private final DownvoteService downvoteService;

    @Autowired
    public VoteController(UpvoteService upvoteService, DownvoteService downvoteService) {
        this.upvoteService = upvoteService;
        this.downvoteService = downvoteService;
    }

    // 🔼 Upvote an Aphorism
    @PostMapping("/upvote/{aphorismId}")
    public void upvote(@PathVariable Long aphorismId, @RequestParam String sageId) {
        upvoteService.upvotePost(aphorismId, sageId);
    }

    // 🔽 Downvote an Aphorism
    @PostMapping("/downvote/{aphorismId}")
    public void downvote(@PathVariable Long aphorismId, @RequestParam String sageId) {
        downvoteService.downvotePost(aphorismId, sageId);
    }

    // 🔄 Remove Upvote
    @DeleteMapping("/upvote/{aphorismId}")
    public void removeUpvote(@PathVariable Long aphorismId, @RequestParam String sageId) {
        upvoteService.removeUpvote(aphorismId, sageId);
    }

    // 🔄 Remove Downvote
    @DeleteMapping("/downvote/{aphorismId}")
    public void removeDownvote(@PathVariable Long aphorismId, @RequestParam String sageId) {
        downvoteService.removeDownvote(aphorismId, sageId);
    }
}
