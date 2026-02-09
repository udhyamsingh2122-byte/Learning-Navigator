package com.lms.learning_navigator.service.impl;

import com.lms.learning_navigator.exception.ResourceNotFoundException;
import com.lms.learning_navigator.model.Subject;
import com.lms.learning_navigator.repository.SubjectRepository;
import com.lms.learning_navigator.service.SubjectService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;

    public SubjectServiceImpl(SubjectRepository repository) {
        this.repository = repository;
    }

    public Subject create(Subject subject) {
        return repository.save(subject);
    }

    public Subject get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
    }

    public List<Subject> getAll() {
        return repository.findAll();
    }
}
