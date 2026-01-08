package com.example.OpenEducation.service;

import com.example.OpenEducation.model.Question;
import com.example.OpenEducation.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    @Autowired
    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // 📋 1️⃣ Get all questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // 🔍 2️⃣ Find questions by creator (Sage ID)
    public List<Question> getQuestionsByCreator(String createdBy) {
        return questionRepository.findByCreatedBy(createdBy);
    }

    // 🔍 3️⃣ Search questions by keyword in the question text
    public List<Question> searchQuestionsByKeyword(String keyword) {
        return questionRepository.findByQuestionContainingIgnoreCase(keyword);
    }

    // 🔍 4️⃣ Get a question by ID
    public Optional<Question> getQuestionById(Long id) {
        return questionRepository.findById(id);
    }

    // 💾 5️⃣ Save a new question
    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    // 🗑 6️⃣ Delete a question by ID
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }
}
