package com.example.OpenEducation.controller;

import com.example.OpenEducation.model.Tag;
import com.example.OpenEducation.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;

    @Autowired
    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    // 🎯 Save a new tag
    @PostMapping("/save")
    public ResponseEntity<Tag> saveTag(@RequestBody Tag tag) {
        Tag savedTag = tagService.saveTag(tag);
        return ResponseEntity.ok(savedTag);
    }

    // 🔍 Find tags by name containing the keyword
    @GetMapping("/search")
    public ResponseEntity<List<Tag>> findTagsByNameLike(@RequestParam String keyword) {
        List<Tag> tags = tagService.findTagsByNameLike(keyword);
        return ResponseEntity.ok(tags);
    }

    // 📋 Retrieve all tags
    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags() {
        List<Tag> tags = tagService.getAllTags();
        return ResponseEntity.ok(tags);
    }
}
