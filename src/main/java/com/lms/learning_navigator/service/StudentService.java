package com.lms.learning_navigator.service;

import com.lms.learning_navigator.model.Student;
import java.util.List;

public interface StudentService {
    Student create(Student student);
    Student get(Long id);
    List<Student> getAll();
}
