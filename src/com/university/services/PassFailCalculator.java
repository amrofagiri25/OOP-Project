package com.university.services;

import com.university.models.GradeCalculator;

public class PassFailCalculator extends GradeCalculator {

    public PassFailCalculator(String courseCode, String studentId) {
        super(courseCode, studentId);
    }

    @Override
    public String calculateGrade(double score) {
        // TODO: score >= 60 -> "Pass", score < 60 -> "Fail"
        return null;
    }

    @Override
    public double calculateGPA(String grade) {
        // TODO: "Pass" -> course credits earned, "Fail" -> 0
        return 0.0;
    }

    @Override
    public boolean isValidScore(double score) {
        return score >= 0.0 && score <= 100.0;
    }
}
