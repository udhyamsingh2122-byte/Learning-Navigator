package com.lms.learning_navigator.service;

import com.lms.learning_navigator.model.Subject;
import java.util.List;

public interface SubjectService {
    Subject create(Subject subject);
    Subject get(Long id);
    List<Subject> getAll();
}
