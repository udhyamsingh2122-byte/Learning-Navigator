package com.lms.learning_navigator.controller;

import com.lms.learning_navigator.dto.SubjectRequestDTO;
import com.lms.learning_navigator.model.Subject;
import com.lms.learning_navigator.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService service;

    public SubjectController(SubjectService service) {
        this.service = service;
    }

    @PostMapping
    public Subject create(@RequestBody SubjectRequestDTO dto) {
        Subject subject = new Subject();
        subject.setSubjectName(dto.subjectName);
        return service.create(subject);
    }

    @GetMapping("/{id}")
    public Subject get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Subject> getAll() {
        return service.getAll();
    }
}
