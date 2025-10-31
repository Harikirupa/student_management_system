package com.example.student.service;

import com.example.student.model.Mark;
import java.util.List;

public interface MarkService {
    Mark saveMark(Mark mark);
    List<Mark> getMarksByStudentId(Long studentId);
}