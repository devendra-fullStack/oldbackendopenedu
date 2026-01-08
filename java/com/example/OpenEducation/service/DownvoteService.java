package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Aphorism;
import com.example.OpenEducation.model.Downvote;
import com.example.OpenEducation.model.VoteId;
import com.example.OpenEducation.repository.AphorismRepository;
import com.example.OpenEducation.repository.DownvoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class DownvoteService {

    private final DownvoteRepository downvoteRepository;
    private final AphorismRepository aphorismRepository;

    @Autowired
    public DownvoteService(DownvoteRepository downvoteRepository, AphorismRepository aphorismRepository) {
        this.downvoteRepository = downvoteRepository;
        this.aphorismRepository = aphorismRepository;
    }

    @Transactional
    public void downvotePost(Long aphorismId, String sageId) {
        VoteId voteId = new VoteId(aphorismId, sageId);

        if (downvoteRepository.existsById(voteId)) {
            throw new IllegalStateException("You have already downvoted this post.");
        }

        Downvote downvote = new Downvote(voteId);
        downvoteRepository.save(downvote);

        // Increment downvote count in Aphorism
        Optional<Aphorism> aphorismOpt = aphorismRepository.findById(aphorismId);
        aphorismOpt.ifPresent(aphorism -> {
            aphorism.setDownvoteCount(aphorism.getDownvoteCount() + 1);
            aphorismRepository.save(aphorism);
        });
    }

    @Transactional
    public void removeDownvote(Long aphorismId, String sageId) {
        VoteId voteId = new VoteId(aphorismId, sageId);

        if (!downvoteRepository.existsById(voteId)) {
            throw new IllegalStateException("You have not downvoted this post.");
        }

        downvoteRepository.deleteById(voteId);

        // Decrement downvote count in Aphorism
        Optional<Aphorism> aphorismOpt = aphorismRepository.findById(aphorismId);
        aphorismOpt.ifPresent(aphorism -> {
            aphorism.setDownvoteCount(Math.max(0, aphorism.getDownvoteCount() - 1));
            aphorismRepository.save(aphorism);
        });
    }
}
