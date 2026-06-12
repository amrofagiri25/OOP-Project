package com.university.notifications;

public class NotificationManager implements NotificationService {

    public NotificationManager() {}

    @Override
    public boolean sendNotification(Notification notification) {
        // TODO: delegate to notification.send()
        return false;
    }

    @Override
    public void notifyEnrollment(String studentId, String courseCode) {
        // TODO: build EmailNotification/SMSNotification and call sendNotification()
    }

    @Override
    public void notifyGradePosted(String studentId, String courseCode, String grade) {
        // TODO: build notification with grade info and call sendNotification()
    }

    @Override
    public void notifyCourseDropped(String studentId, String courseCode) {
        // TODO: build notification with drop confirmation and call sendNotification()
    }

    @Override
    public void sendAnnouncement(String[] recipientIds, String subject, String message) {
        // TODO: iterate recipientIds, create InAppNotification for each, call sendNotification()
    }
}
