package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Tag;
import com.example.OpenEducation.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TagService {

    private final TagRepository tagRepository;

    @Autowired
    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    // Save a new tag or update usageCount if already exists
    public Tag saveTag(Tag tag) {
        Optional<Tag> existingTag = tagRepository.findById(tag.getTagName());
        if (existingTag.isPresent()) {
            Tag currentTag = existingTag.get();
            currentTag.setUsageCount(currentTag.getUsageCount() + 1);
            return tagRepository.save(currentTag);
        }
        return tagRepository.save(tag);
    }

    // Find tags by name (like search)
    public List<Tag> findTagsByNameLike(String keyword) {
        return tagRepository.findTagsByNameLike(keyword);
    }

    // Retrieve all tags
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }
}
