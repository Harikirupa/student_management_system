package com.example.student.repository;

import com.example.student.model.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long> {

    // Custom query to find all marks for a specific student
    @Query("SELECT m FROM Mark m JOIN FETCH m.subject WHERE m.student.id = :studentId")
    List<Mark> findByStudentIdWithSubject(Long studentId);
}