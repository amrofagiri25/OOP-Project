package com.university.reports;

import java.io.FileWriter;
import java.io.IOException;

public class ReportManager implements ReportGenerator {

    public ReportManager() {}

    @Override
    public Report generateTranscript(String studentId) {
        // TODO: fetch student + grades from repository, return new Transcript(...)
        return null;
    }

    @Override
    public Report generateCourseRoster(String courseCode) {
        // TODO: fetch course + enrolled users from repository, return new CourseRoster(...)
        return null;
    }

    @Override
    public Report generateTeachingLoad(String instructorId) {
        // TODO: fetch instructor + courses from repository, return new TeachingLoad(...)
        return null;
    }

    @Override
    public Report generateDepartmentSummary(String department) {
        // TODO: fetch department courses + users from repository, return new DepartmentSummary(...)
        return null;
    }

    @Override
    public boolean saveReport(Report report, String filename) {
        if (!report.validate()) return false;
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(report.generateReport());
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save report: " + e.getMessage());
            return false;
        }
    }
}
