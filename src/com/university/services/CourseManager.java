package com.university.services;

import com.university.models.Course;
import com.university.repositories.DataRepository;

public class CourseManager {

    private DataRepository repository;

    public CourseManager(DataRepository repository) {
        this.repository = repository;
    }

    public boolean createCourse(Course course) {
        // TODO: validate credits > 0, capacity > 0, unique courseCode
        return repository.saveCourse(course);
    }

    public boolean updateCourse(Course course) {
        // TODO: validate updated fields before persisting
        return repository.updateCourse(course);
    }

    public boolean deleteCourse(String courseCode) {
        // TODO: check no active enrollments before deletion
        return repository.deleteCourse(courseCode);
    }

    public Course getCourseByCode(String courseCode) {
        return repository.getCourseByCode(courseCode);
    }

    public Course[] getAllCourses() {
        return repository.getAllCourses();
    }

    public Course[] filterCoursesByDepartment(String department) {
        // TODO: iterate getAllCourses() and filter by department field
        return new Course[0];
    }

    public Course[] filterCoursesByInstructor(String instructorId) {
        // TODO: iterate getAllCourses() and filter by instructorId field
        return new Course[0];
    }
}
