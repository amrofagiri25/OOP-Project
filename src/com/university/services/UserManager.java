package com.university.services;

import com.university.models.User;
import com.university.repositories.DataRepository;

public class UserManager {

    private DataRepository repository;

    public UserManager(DataRepository repository) {
        this.repository = repository;
    }

    public boolean createUser(User user) {
        if (user == null) {
            return false;
        }

        if (user.getUserId() == null || user.getUserId().trim().isEmpty()) {
            return false;
        }

        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return false;
        }

        // Check if user ID already exists
        User existingUser = repository.getUserById(user.getUserId());
        if (existingUser != null) {
            return false;
        }

        // Check if username already exists
        User[] allUsers = repository.getAllUsers();
        if (allUsers != null) {
            for (User currentUser : allUsers) {
                if (currentUser != null &&
                    currentUser.getUsername().equalsIgnoreCase(user.getUsername())) {
                    return false;
                }
            }
        }

        return repository.saveUser(user);
    }

    public boolean updateUser(User user) {
        if (user == null) {
            return false;
        }

        if (user.getUserId() == null || user.getUserId().trim().isEmpty()) {
            return false;
        }

        User existingUser = repository.getUserById(user.getUserId());
        if (existingUser == null) {
            return false;
        }

        return repository.updateUser(user);
    }

    public boolean deleteUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return false;
        }

        User existingUser = repository.getUserById(userId);
        if (existingUser == null) {
            return false;
        }

        return repository.deleteUser(userId);
    }

    public User getUserById(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return null;
        }

        return repository.getUserById(userId);
    }

    public User[] getAllUsers() {
        return repository.getAllUsers();
    }
}
