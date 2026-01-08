package com.example.OpenEducation.controller;

import com.example.OpenEducation.model.Question;
import com.example.OpenEducation.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // 📋 1️⃣ Get all questions
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    // 🔍 2️⃣ Find questions by creator (Sage ID)
    @GetMapping("/creator/{sageId}")
    public ResponseEntity<List<Question>> getQuestionsByCreator(@PathVariable String sageId) {
        return ResponseEntity.ok(questionService.getQuestionsByCreator(sageId));
    }

    // 🔍 3️⃣ Search questions by keyword in the question text
    @GetMapping("/search")
    public ResponseEntity<List<Question>> searchQuestionsByKeyword(@RequestParam String keyword) {
        return ResponseEntity.ok(questionService.searchQuestionsByKeyword(keyword));
    }

    // 🔍 4️⃣ Get a question by ID
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        Optional<Question> question = questionService.getQuestionById(id);
        return question.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 💾 5️⃣ Save a new question
    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody Question question) {
        return ResponseEntity.ok(questionService.saveQuestion(question));
    }

    // 🗑 6️⃣ Delete a question by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
