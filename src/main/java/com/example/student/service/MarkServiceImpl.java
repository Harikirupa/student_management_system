package com.example.student.service;

import com.example.student.model.Mark;
import com.example.student.repository.MarkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarkServiceImpl implements MarkService {

    @Autowired
    private MarkRepository markRepository;

    @Override
    public Mark saveMark(Mark mark) {
        return markRepository.save(mark);
    }

    @Override
    public List<Mark> getMarksByStudentId(Long studentId) {
        return markRepository.findByStudentIdWithSubject(studentId);
    }
}