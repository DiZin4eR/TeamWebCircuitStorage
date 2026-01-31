package com.teamweb.web.controller;

import com.teamweb.domain.Student;
import com.teamweb.service.persistence.StudentPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentsController {

    private final StudentPersistenceService studentService;

    @GetMapping("/all")
    public String getAllStudents(
            @RequestParam(required = false) String query,
            Model model
    ) {
        List<Student> students;

        if (query == null || query.isBlank()) {
            students = studentService.findAll();
        } else {
            students = studentService.search(query);
        }

        model.addAttribute("students", students);
        model.addAttribute("query", query);

        return "students";
    }

}
