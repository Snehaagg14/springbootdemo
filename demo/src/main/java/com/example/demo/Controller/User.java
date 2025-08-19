package com.example.demo.controller;

public class User {
    private String name;
    private String email;
    private static long counter = 0;
private long id;

public User() {
    this.id = ++counter; // auto-generate unique id
}

public long getId() { return id; }
public void setId(long id) { this.id = id; }


    // getters & setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
