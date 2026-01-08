package com.example.OpenEducation.controller;

import com.example.OpenEducation.model.Aphorism;
import com.example.OpenEducation.service.AphorismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aphorisms") // Base URL for all endpoints
public class AphorismController {

    private final AphorismService aphorismService;

    @Autowired
    public AphorismController(AphorismService aphorismService) {
        this.aphorismService = aphorismService;
    }

    // 📋 1️⃣ Get all aphorisms
    @GetMapping
    public ResponseEntity<List<Aphorism>> getAllAphorisms() {
        List<Aphorism> aphorisms = aphorismService.findAll();
        return ResponseEntity.ok(aphorisms);
    }

    // 🔍 2️⃣ Search aphorisms by title keyword
    @GetMapping("/search")
    public ResponseEntity<List<Aphorism>> searchAphorismsByTitle(@RequestParam String keyword) {
        List<Aphorism> aphorisms = aphorismService.findByTitleContaining(keyword);
        return ResponseEntity.ok(aphorisms);
    }

    // 🔍 3️⃣ Get aphorisms by tag
    @GetMapping("/tag/{tagName}")
    public ResponseEntity<List<Aphorism>> getAphorismsByTag(@PathVariable String tagName) {
        List<Aphorism> aphorisms = aphorismService.findByTag(tagName);
        return ResponseEntity.ok(aphorisms);
    }

    // 🔍 4️⃣ Get aphorisms by multiple tags
    @GetMapping("/tags")
    public ResponseEntity<List<Aphorism>> getAphorismsByTags(@RequestParam List<String> tags) {
        List<Aphorism> aphorisms = aphorismService.findByTags(tags);
        return ResponseEntity.ok(aphorisms);
    }

    // 💾 5️⃣ Create a new aphorism
    @PostMapping
    public ResponseEntity<Aphorism> createAphorism(@RequestBody Aphorism aphorism) {
        Aphorism savedAphorism = aphorismService.savePost(aphorism);
        return ResponseEntity.ok(savedAphorism);
    }
}
