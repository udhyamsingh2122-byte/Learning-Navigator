package com.lms.learning_navigator.repository;

import com.lms.learning_navigator.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
