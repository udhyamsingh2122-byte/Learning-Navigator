package com.lms.learning_navigator.repository;

import com.lms.learning_navigator.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {}
