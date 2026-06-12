package com.university.notifications;

public class EmailNotification extends Notification {

    private String emailAddress;

    public EmailNotification(String notificationId, String recipient, String subject,
                             String message, String timestamp, String emailAddress) {
        super(notificationId, recipient, subject, message, timestamp);
        this.emailAddress = emailAddress;
    }

    public String getEmailAddress() { return emailAddress; }

    @Override
    public boolean send() {
        // TODO: simulate sending email to emailAddress
        return false;
    }

    @Override
    public String getNotificationType() { return "EMAIL"; }

    @Override
    public String formatMessage() {
        // TODO: format as "To: <email>\nSubject: <subject>\n\n<message>"
        return null;
    }
}
