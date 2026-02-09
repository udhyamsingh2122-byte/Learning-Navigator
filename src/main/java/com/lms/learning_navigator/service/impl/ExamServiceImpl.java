package com.lms.learning_navigator.service.impl;

import com.lms.learning_navigator.exception.InvalidOperationException;
import com.lms.learning_navigator.exception.ResourceNotFoundException;
import com.lms.learning_navigator.model.Exam;
import com.lms.learning_navigator.model.Student;
import com.lms.learning_navigator.repository.ExamRepository;
import com.lms.learning_navigator.repository.StudentRepository;
import com.lms.learning_navigator.service.ExamService;
import org.springframework.stereotype.Service;

@Service
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final StudentRepository studentRepository;

    public ExamServiceImpl(ExamRepository examRepository,
                           StudentRepository studentRepository) {
        this.examRepository = examRepository;
        this.studentRepository = studentRepository;
    }

    public void registerStudent(Long examId, Long studentId) {

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (!student.getEnrolledSubjects().contains(exam.getSubject())) {
            throw new InvalidOperationException("Student not enrolled in subject");
        }

        exam.getStudents().add(student);
        student.getRegisteredExams().add(exam);

        examRepository.save(exam);
        studentRepository.save(student);
    }
}
