package com.university.auth;

import com.university.models.User;

public class Session {

    private static final long SESSION_TIMEOUT_MS = 30 * 60 * 1000; // 30 minutes

    private User user;
    private long loginTime;
    private long lastActivityTime;

    public Session(User user) {
        this.user = user;
        this.loginTime = System.currentTimeMillis();
        this.lastActivityTime = this.loginTime;
    }

    public User getUser() { return user; }

    public long getLoginTime() { return loginTime; }

    public long getDurationMs() { return System.currentTimeMillis() - loginTime; }

    public boolean isExpired() {
        return System.currentTimeMillis() - lastActivityTime > SESSION_TIMEOUT_MS;
    }

    public void updateActivity() { this.lastActivityTime = System.currentTimeMillis(); }

    public void invalidate() { this.user = null; }

    public boolean isValid() { return user != null && !isExpired(); }
}
