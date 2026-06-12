package com.university.notifications;

public class InAppNotification extends Notification {

    private boolean isRead;

    public InAppNotification(String notificationId, String recipient, String subject,
                             String message, String timestamp) {
        super(notificationId, recipient, subject, message, timestamp);
        this.isRead = false;
    }

    public boolean isRead() { return isRead; }
    public void markAsRead() { this.isRead = true; }

    @Override
    public boolean send() {
        // TODO: store notification in user's in-app inbox
        return false;
    }

    @Override
    public String getNotificationType() { return "IN_APP"; }

    @Override
    public String formatMessage() {
        // TODO: format as "[subject]\n[message]\n[timestamp] - [read/unread]"
        return null;
    }
}
