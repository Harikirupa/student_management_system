package com.example.student.service;

import com.example.student.model.Subject;
import java.util.List;

public interface SubjectService {
    List<Subject> getAllSubjects();
    Subject saveSubject(Subject subject);
    Subject getSubjectById(Long id);
}