package com.example.student.service;

import com.example.student.model.Subject;
import com.example.student.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }
    
    @Override
    public Subject getSubjectById(Long id) {
         return subjectRepository.findById(id).orElseThrow(() -> new RuntimeException("Subject not found for id :: " + id));
    }
}