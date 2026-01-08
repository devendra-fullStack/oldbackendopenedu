package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Aphorism;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AphorismRepository extends JpaRepository<Aphorism, Long> {

    // Find all posts created by a specific user
    List<Aphorism> findBySageId(String sageId);

    // 🔍 Find posts by title containing keyword
    List<Aphorism> findByTitleContainingIgnoreCase(String keyword);
    // Search by keyword in the related question's text
    @Query("SELECT a FROM Aphorism a JOIN Question q ON a.questionId = q.id WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Aphorism> searchByTitle(@Param("keyword") String keyword);

    // Find posts by question ID
    List<Aphorism> findByQuestionId(Long questionId);

    // 🔍 Find posts by tag name
    @Query("SELECT a FROM Aphorism a JOIN a.tags t WHERE LOWER(t.tagName) = LOWER(:tagName)")
    List<Aphorism> findByTag(@Param("tagName") String tagName);

    // 🔍 Find posts by multiple tags
    @Query("SELECT DISTINCT a FROM Aphorism a JOIN a.tags t WHERE LOWER(t.tagName) IN :tagNames")
    List<Aphorism> findByTags(@Param("tagNames") List<String> tagNames);
}
