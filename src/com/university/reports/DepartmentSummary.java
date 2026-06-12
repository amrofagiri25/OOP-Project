package com.university.reports;

import com.university.models.Course;
import com.university.models.User;

public class DepartmentSummary extends Report {

    private String department;
    private Course[] courses;
    private User[] users;

    public DepartmentSummary(String reportId, String generatedDate,
                             String department, Course[] courses, User[] users) {
        super(reportId, "Department Summary", generatedDate);
        this.department = department;
        this.courses = courses;
        this.users = users;
    }

    @Override
    public String generateReport() {
        // TODO: total courses, total instructors, total students, avg enrollment per course
        return null;
    }

    @Override
    public String getReportType() { return "DEPARTMENT_SUMMARY"; }

    @Override
    public boolean validate() {
        return department != null && !department.isEmpty();
    }
}
