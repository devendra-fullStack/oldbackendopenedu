package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Aphorism;
import com.example.OpenEducation.repository.AphorismRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AphorismService {

    private final AphorismRepository aphorismRepository;

    @Autowired
    public AphorismService(AphorismRepository aphorismRepository) {
        this.aphorismRepository = aphorismRepository;
    }

    // 🔍 Find aphorisms by title keyword
    public List<Aphorism> findByTitleContaining(String keyword) {
        return aphorismRepository.findByTitleContainingIgnoreCase(keyword);
    }

    // 🔍 Find aphorisms by a single tag
    public List<Aphorism> findByTag(String tagName) {
        return aphorismRepository.findByTag(tagName);
    }

    // 🔍 Find aphorisms by multiple tags
    public List<Aphorism> findByTags(List<String> tags) {
        return aphorismRepository.findByTags(tags);
    }

    // 📋 Retrieve all aphorisms
    public List<Aphorism> findAll() {
        return aphorismRepository.findAll();
    }

    // 💾 Save or update an aphorism
    public Aphorism savePost(Aphorism aphorism) {
        if (aphorism == null) {
            throw new IllegalArgumentException("Aphorism cannot be null.");
        }
        return aphorismRepository.save(aphorism);
    }
}
