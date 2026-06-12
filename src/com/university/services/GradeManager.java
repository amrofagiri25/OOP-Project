package com.university.services;

import com.university.models.Grade;
import com.university.models.GradeCalculator;
import com.university.notifications.NotificationService;
import com.university.repositories.DataRepository;

public class GradeManager {

    private DataRepository repository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;

    public GradeManager(DataRepository repository, NotificationService notificationService,
                        GradeCalculator gradeCalculator) {
        this.repository = repository;
        this.notificationService = notificationService;
        this.gradeCalculator = gradeCalculator;
    }

    public Grade assignGrade(String studentId, String courseCode, double score, String semester) {
        // TODO: use gradeCalculator.calculateGrade(score), create Grade, save, notify student
        return null;
    }

    public boolean updateGrade(Grade grade) {
        // TODO: recalculate letter grade, update student GPA, persist
        return false;
    }

    public double calculateStudentGPA(String studentId) {
        // TODO: fetch all grades, use gradeCalculator.calculateGPA(), compute weighted average
        return 0.0;
    }

    public Grade[] getStudentGrades(String studentId) {
        return repository.getGradesByStudent(studentId);
    }

    public Grade[] getCourseGrades(String courseCode) {
        return repository.getGradesByCourse(courseCode);
    }
}
