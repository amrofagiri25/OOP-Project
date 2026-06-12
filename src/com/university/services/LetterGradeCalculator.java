package com.university.services;

import com.university.models.GradeCalculator;

public class LetterGradeCalculator extends GradeCalculator {

    public LetterGradeCalculator(String courseCode, String studentId) {
        super(courseCode, studentId);
    }

    @Override
    public String calculateGrade(double score) {
        // TODO: 90-100 -> A, 80-89 -> B, 70-79 -> C, 60-69 -> D, <60 -> F
        return null;
    }

    @Override
    public double calculateGPA(String grade) {
        // TODO: A->4.0, B->3.0, C->2.0, D->1.0, F->0.0
        return 0.0;
    }

    @Override
    public boolean isValidScore(double score) {
        return score >= 0.0 && score <= 100.0;
    }
}
