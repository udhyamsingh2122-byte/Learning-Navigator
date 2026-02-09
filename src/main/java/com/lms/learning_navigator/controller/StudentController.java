package com.lms.learning_navigator.controller;

import com.lms.learning_navigator.dto.StudentRequestDTO;
import com.lms.learning_navigator.model.Student;
import com.lms.learning_navigator.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student create(@RequestBody StudentRequestDTO dto) {
        Student student = new Student();
        student.setName(dto.name);
        return service.create(student);
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }
}
