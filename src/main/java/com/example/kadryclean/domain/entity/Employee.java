package com.example.kadryclean.domain.entity;

public class Employee {
    private final int id;
    private final String fullName;
    private final String position;

    public Employee(int id, String fullName, String position) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }
}

