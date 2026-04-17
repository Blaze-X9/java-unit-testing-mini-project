package com.example;

public class User {

    private final String name;
    private final String email;

    public User(String name, String email) {
        if (name == null || email == null) {
            throw new IllegalArgumentException("Name and email are required");
        }
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}