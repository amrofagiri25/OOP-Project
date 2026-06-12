package com.university.reports;

import com.university.models.Course;
import com.university.models.Instructor;

public class TeachingLoad extends Report {

    private Instructor instructor;
    private Course[] courses;

    public TeachingLoad(String reportId, String generatedDate, Instructor instructor, Course[] courses) {
        super(reportId, "Teaching Load", generatedDate);
        this.instructor = instructor;
        this.courses = courses;
    }

    @Override
    public String generateReport() {
        // TODO: format header, list each course (code, title, credits, enrollment count)
        return null;
    }

    @Override
    public String getReportType() { return "TEACHING_LOAD"; }

    @Override
    public boolean validate() {
        return instructor != null && courses != null;
    }
}
