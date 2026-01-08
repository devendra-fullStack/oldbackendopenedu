package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    // Find all questions created by a specific user
    List<Question> findByCreatedBy(String createdBy);

    // Search questions containing specific text
    List<Question> findByQuestionContainingIgnoreCase(String keyword);
}
