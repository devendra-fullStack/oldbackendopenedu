package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Aphorism;
import com.example.OpenEducation.model.Upvote;
import com.example.OpenEducation.model.VoteId;
import com.example.OpenEducation.repository.AphorismRepository;
import com.example.OpenEducation.repository.UpvoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UpvoteService {

    private final UpvoteRepository upvoteRepository;
    private final AphorismRepository aphorismRepository;

    @Autowired
    public UpvoteService(UpvoteRepository upvoteRepository, AphorismRepository aphorismRepository) {
        this.upvoteRepository = upvoteRepository;
        this.aphorismRepository = aphorismRepository;
    }

    @Transactional
    public void upvotePost(Long aphorismId, String sageId) {
        VoteId voteId = new VoteId(aphorismId, sageId);

        if (upvoteRepository.existsById(voteId)) {
            throw new IllegalStateException("You have already upvoted this post.");
        }

        Upvote upvote = new Upvote(voteId);
        upvoteRepository.save(upvote);

        // Increment upvote count in Aphorism
        Optional<Aphorism> aphorismOpt = aphorismRepository.findById(aphorismId);
        aphorismOpt.ifPresent(aphorism -> {
            aphorism.setUpvoteCount(aphorism.getUpvoteCount() + 1);
            aphorismRepository.save(aphorism);
        });
    }

    @Transactional
    public void removeUpvote(Long aphorismId, String sageId) {
        VoteId voteId = new VoteId(aphorismId, sageId);

        if (!upvoteRepository.existsById(voteId)) {
            throw new IllegalStateException("You have not upvoted this post.");
        }

        upvoteRepository.deleteById(voteId);

        // Decrement upvote count in Aphorism
        Optional<Aphorism> aphorismOpt = aphorismRepository.findById(aphorismId);
        aphorismOpt.ifPresent(aphorism -> {
            aphorism.setUpvoteCount(Math.max(0, aphorism.getUpvoteCount() - 1));
            aphorismRepository.save(aphorism);
        });
    }
}
