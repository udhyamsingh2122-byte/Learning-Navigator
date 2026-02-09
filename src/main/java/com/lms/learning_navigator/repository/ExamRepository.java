package com.lms.learning_navigator.repository;

import com.lms.learning_navigator.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepository extends JpaRepository<Exam, Long> {}
