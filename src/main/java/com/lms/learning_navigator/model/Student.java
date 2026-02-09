package com.lms.learning_navigator.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String name;

    @ManyToMany
    private Set<Subject> enrolledSubjects = new HashSet<>();

    @ManyToMany
    private Set<Exam> registeredExams = new HashSet<>();

    public Long getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Subject> getEnrolledSubjects() {
        return enrolledSubjects;
    }

    public Set<Exam> getRegisteredExams() {
        return registeredExams;
    }
}
