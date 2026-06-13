package com.university.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Instructor extends User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String instructorId;
    private String department;
    private String officeHours;
    private List<String> coursesTaught;

    public Instructor(String userId, String username, String password, String email,
        String fullName, String instructorId, String department, String officeHours) {
        super(userId, username, password, email, fullName);
        this.instructorId = instructorId;
        this.department = department;
        this.officeHours = officeHours;
        this.coursesTaught = new ArrayList<>();
    }

    public String getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(String instructorId) {
        if (instructorId != null && !instructorId.trim().isEmpty()) {
            this.instructorId = instructorId;
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department;
        }
    }

    public String getOfficeHours() {
        return officeHours;
    }

    public void setOfficeHours(String officeHours) {
        if (officeHours != null && !officeHours.trim().isEmpty()) {
            this.officeHours = officeHours;
        }
    }

    public List<String> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    public void addCourse(String courseCode) {
        if (courseCode != null && !courseCode.trim().isEmpty()) {
            if (!coursesTaught.contains(courseCode)) {
                coursesTaught.add(courseCode);
            }
        }
    }

    public boolean removeCourse(String courseCode) {
        return coursesTaught.remove(courseCode);
    }

    @Override
    public void displayInfo() {
        System.out.println("\n========== INSTRUCTOR INFORMATION ==========");
        System.out.println("Instructor ID : " + instructorId);
        System.out.println("Name          : " + getFullName());
        System.out.println("Email         : " + getEmail());
        System.out.println("Department    : " + department);
        System.out.println("Office Hours  : " + officeHours);
        System.out.println("Courses Taught: " + coursesTaught);
        System.out.println("============================================\n");
    }

    @Override
    public String getRole() {
        return "INSTRUCTOR";
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "instructorId='" + instructorId + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
