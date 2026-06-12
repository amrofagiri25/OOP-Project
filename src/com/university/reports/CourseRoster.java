package com.university.reports;

import com.university.models.Course;
import com.university.models.User;

public class CourseRoster extends Report {

    private Course course;
    private User[] enrolledStudents;

    public CourseRoster(String reportId, String generatedDate, Course course, User[] enrolledStudents) {
        super(reportId, "Course Roster", generatedDate);
        this.course = course;
        this.enrolledStudents = enrolledStudents;
    }

    @Override
    public String generateReport() {
        // TODO: format header, list each enrolled student (id, name, email)
        return null;
    }

    @Override
    public String getReportType() { return "COURSE_ROSTER"; }

    @Override
    public boolean validate() {
        return course != null;
    }
}
