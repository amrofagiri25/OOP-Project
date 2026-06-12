package com.university.notifications;

public class SMSNotification extends Notification {

    private String phoneNumber;

    public SMSNotification(String notificationId, String recipient, String subject,
                           String message, String timestamp, String phoneNumber) {
        super(notificationId, recipient, subject, message, timestamp);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() { return phoneNumber; }

    @Override
    public boolean send() {
        // TODO: simulate sending SMS to phoneNumber
        return false;
    }

    @Override
    public String getNotificationType() { return "SMS"; }

    @Override
    public String formatMessage() {
        // TODO: format as short SMS-style text (160 char limit awareness)
        return null;
    }
}
