package com.university.services;

import com.university.models.Enrollment;
import com.university.notifications.NotificationService;
import com.university.repositories.DataRepository;

public class EnrollmentManager implements EnrollmentService {

    private DataRepository repository;
    private NotificationService notificationService;

    public EnrollmentManager(DataRepository repository, NotificationService notificationService) {
        this.repository = repository;
        this.notificationService = notificationService;
    }

    @Override
    public Enrollment enrollStudent(String studentId, String courseCode, String semester) {
        // TODO: checkPrerequisites, checkCreditLimit, course.isFull(), create & save enrollment
        return null;
    }

    @Override
    public boolean dropCourse(String studentId, String courseCode) {
        // TODO: find active enrollment, set status to DROPPED, remove from course, notify
        return false;
    }

    @Override
    public boolean checkPrerequisites(String studentId, String courseCode) {
        // TODO: get course prerequisites, check against student completedCourses
        return false;
    }

    @Override
    public boolean checkCreditLimit(String studentId, int additionalCredits) {
        // TODO: sum credits of ACTIVE enrollments, ensure total <= 18
        return false;
    }

    @Override
    public Enrollment[] getStudentEnrollments(String studentId) {
        return repository.getEnrollmentsByStudent(studentId);
    }

    @Override
    public Enrollment[] getCourseEnrollments(String courseCode) {
        return repository.getEnrollmentsByCourse(courseCode);
    }
}
