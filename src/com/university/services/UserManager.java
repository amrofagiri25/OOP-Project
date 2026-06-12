package com.university.services;

import com.university.models.User;
import com.university.repositories.DataRepository;

public class UserManager {

    private DataRepository repository;

    public UserManager(DataRepository repository) {
        this.repository = repository;
    }

    public boolean createUser(User user) {
        // TODO: validate user, check for duplicate userId/username, then persist
        return repository.saveUser(user);
    }

    public boolean updateUser(User user) {
        // TODO: validate updated fields before persisting
        return repository.updateUser(user);
    }

    public boolean deleteUser(String userId) {
        // TODO: check for active enrollments before deletion
        return repository.deleteUser(userId);
    }

    public User getUserById(String userId) {
        return repository.getUserById(userId);
    }

    public User[] getAllUsers() {
        return repository.getAllUsers();
    }
}
