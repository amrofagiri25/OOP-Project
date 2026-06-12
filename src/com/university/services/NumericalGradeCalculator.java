package com.university.services;

import com.university.models.GradeCalculator;

public class NumericalGradeCalculator extends GradeCalculator {

    public NumericalGradeCalculator(String courseCode, String studentId) {
        super(courseCode, studentId);
    }

    @Override
    public String calculateGrade(double score) {
        // TODO: return raw score as string
        return null;
    }

    @Override
    public double calculateGPA(String grade) {
        // TODO: convert numerical score to 4.0 scale (score / 100.0 * 4.0)
        return 0.0;
    }

    @Override
    public boolean isValidScore(double score) {
        return score >= 0.0 && score <= 100.0;
    }
}
