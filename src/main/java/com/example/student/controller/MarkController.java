package com.example.student.controller;

import com.example.student.model.Mark;
import com.example.student.model.Student;
import com.example.student.model.Subject;
import com.example.student.service.MarkService;
import com.example.student.service.StudentService;
import com.example.student.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MarkController {

    @Autowired
    private MarkService markService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    // Handler to show the form for adding a mark to a specific student
    @GetMapping("/students/{studentId}/marks/new")
    public String addMarkForm(@PathVariable Long studentId, Model model) {
        Student student = studentService.getStudentById(studentId);
        List<Subject> subjects = subjectService.getAllSubjects();
        
        model.addAttribute("student", student);
        model.addAttribute("subjects", subjects);
        model.addAttribute("mark", new Mark()); // Bind a new mark object
        
        return "add_mark"; // Returns add_mark.html
    }

    // Handler to save the mark
    @PostMapping("/students/{studentId}/marks")
    public String saveMark(@PathVariable Long studentId,
                           @RequestParam("subjectId") Long subjectId,
                           @RequestParam("score") int score) {
        
        Student student = studentService.getStudentById(studentId);
        Subject subject = subjectService.getSubjectById(subjectId);
        
        Mark newMark = new Mark();
        newMark.setStudent(student);
        newMark.setSubject(subject);
        newMark.setScore(score);
        
        markService.saveMark(newMark);
        
        // Redirect to the student's report page
        return "redirect:/students/report/" + studentId;
    }
}