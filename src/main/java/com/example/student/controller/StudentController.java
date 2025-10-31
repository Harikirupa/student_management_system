package com.example.student.controller;

import com.example.student.model.Mark;
import com.example.student.model.Student;
import com.example.student.service.MarkService;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private MarkService markService;
    
    // Home page
    @GetMapping("/")
    public String viewHomePage() {
        return "index";
    }

    // Handler for listing all students
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students"; // Returns students.html
    }

    // Handler to show the form for adding a new student
    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "create_student"; // Returns create_student.html
    }

    // Handler to save the new student
    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    // Handler to show the form for editing a student
    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "edit_student"; // Returns edit_student.html
    }

    // Handler to update the student
    @PostMapping("/students/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute("student") Student student,
                                Model model) {
        // Get existing student from database by id
        Student existingStudent = studentService.getStudentById(id);
        existingStudent.setId(id);
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDateOfBirth(student.getDateOfBirth());

        // Save updated student object
        studentService.saveStudent(existingStudent);
        return "redirect:/students";
    }

    // Handler for deleting a student
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return "redirect:/students";
    }

    // Handler for viewing a student's report card
    @GetMapping("/students/report/{id}")
    public String viewStudentReport(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        List<Mark> marks = markService.getMarksByStudentId(id);
        
        // Calculate average
        double average = marks.stream()
                .mapToInt(Mark::getScore)
                .average()
                .orElse(0.0);
        
        model.addAttribute("student", student);
        model.addAttribute("marks", marks);
        model.addAttribute("average", String.format("%.2f", average)); // Format to 2 decimal places
        
        return "student_report"; // Returns student_report.html
    }
}