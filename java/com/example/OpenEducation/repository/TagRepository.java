package com.example.OpenEducation.repository;

import com.example.OpenEducation.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, String> {

    // Find tags with names containing the given keyword (case-insensitive)
    @Query("SELECT t FROM Tag t WHERE LOWER(t.tagName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Tag> findTagsByNameLike(@Param("keyword") String keyword);
}
