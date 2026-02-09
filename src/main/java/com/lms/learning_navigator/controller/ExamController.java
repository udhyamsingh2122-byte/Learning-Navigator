package com.lms.learning_navigator.controller;

import com.lms.learning_navigator.service.ExamService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exams")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @PostMapping("/{examId}")
    public String registerStudent(@PathVariable Long examId,
                                  @RequestParam Long studentId) {
        examService.registerStudent(examId, studentId);
        return "Student registered successfully";
    }
}
