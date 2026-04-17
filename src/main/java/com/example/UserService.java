package com.example;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getUserDisplayName(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid user id");
        }

        User user = repository.findById(id);

        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        return user.getName() + " <" + user.getEmail() + ">";
    }
}
