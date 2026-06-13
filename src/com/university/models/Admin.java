package com.university.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Admin extends User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String adminId;
    private String department;
    private List<String> permissions;

    public Admin(String userId, String username, String password, String email,
        String fullName, String adminId, String department) {
        super(userId, username, password, email, fullName);
        this.adminId = adminId;
        this.department = department;
        this.permissions = new ArrayList<>();
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        if (adminId != null && !adminId.trim().isEmpty()) {
            this.adminId = adminId;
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

    public List<String> getPermissions() {
        return new ArrayList<>(permissions);
    }

    public void addPermission(String permission) {
        if (permission != null && !permission.trim().isEmpty()) {
            if (!permissions.contains(permission)) {
                permissions.add(permission);
            }
        }
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    @Override
    public void displayInfo() {
        System.out.println("\n========== ADMIN INFORMATION ==========");
        System.out.println("Admin ID    : " + adminId);
        System.out.println("Name        : " + getFullName());
        System.out.println("Email       : " + getEmail());
        System.out.println("Department  : " + department);
        System.out.println("Permissions : " + permissions);
        System.out.println("=======================================\n");
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminId='" + adminId + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
