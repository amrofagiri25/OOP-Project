package com.university.reports;

import com.university.models.Grade;
import com.university.models.Student;

public class Transcript extends Report {

    private Student student;
    private Grade[] grades;

    public Transcript(String reportId, String generatedDate, Student student, Grade[] grades) {
        super(reportId, "Student Transcript", generatedDate);
        this.student = student;
        this.grades = grades;
    }

    @Override
    public String generateReport() {
        // TODO: format header, list each grade (courseCode, score, letterGrade), show cumulative GPA
        return null;
    }

    @Override
    public String getReportType() { return "TRANSCRIPT"; }

    @Override
    public boolean validate() {
        // TODO: return false if student or grades is null
        return student != null && grades != null;
    }
}
