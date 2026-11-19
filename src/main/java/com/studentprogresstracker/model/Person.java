package com.studentprogresstracker.model;

import java.io.Serializable;

public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String fullName;
    private String email;
    protected Person(String id, String fullName, String email) {
        this.id = id; setFullName(fullName); setEmail(email);
    }
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Name is required.");
        fullName = value.trim();
    }
    public String getEmail() { return email; }
    public void setEmail(String value) {
        if (value == null || !value.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new IllegalArgumentException("Enter a valid email address.");
        email = value.trim();
    }
    public abstract String getRoleLabel();
}
