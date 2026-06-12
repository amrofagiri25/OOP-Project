package com.university.auth;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccessControl {

    private static final Map<String, List<String>> ROLE_PERMISSIONS = new HashMap<>();

    static {
        ROLE_PERMISSIONS.put("ADMIN", Arrays.asList(
                "MANAGE_USERS", "MANAGE_COURSES", "ENROLL_STUDENT",
                "ASSIGN_GRADE", "VIEW_TRANSCRIPT", "GENERATE_REPORT", "SEND_ANNOUNCEMENT"
        ));
        ROLE_PERMISSIONS.put("INSTRUCTOR", Arrays.asList(
                "ASSIGN_GRADE", "VIEW_TRANSCRIPT", "GENERATE_REPORT", "MANAGE_OWN_COURSES"
        ));
        ROLE_PERMISSIONS.put("STUDENT", Arrays.asList(
                "ENROLL_STUDENT", "DROP_COURSE", "VIEW_TRANSCRIPT"
        ));
    }

    public boolean isAllowed(String role, String action) {
        List<String> permissions = ROLE_PERMISSIONS.get(role);
        return permissions != null && permissions.contains(action);
    }

    public List<String> getPermissionsForRole(String role) {
        return ROLE_PERMISSIONS.getOrDefault(role, Arrays.asList());
    }
}
