package com.lms.learning_navigator.service.impl;

import com.lms.learning_navigator.exception.ResourceNotFoundException;
import com.lms.learning_navigator.model.Student;
import com.lms.learning_navigator.repository.StudentRepository;
import com.lms.learning_navigator.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    public List<Student> getAll() {
        return repository.findAll();
    }
}
