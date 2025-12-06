package com.example.kadryclean.domain.entity;

public class Order {
    public enum Type {
        HIRING,
        DISMISSAL
    }

    public enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    private final int id;
    private final int employeeId;
    private final Type type;
    private Status status;

    public Order(int id, int employeeId, Type type) {
        this.id = id;
        this.employeeId = employeeId;
        this.type = type;
        this.status = Status.PENDING;
    }

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public Type getType() {
        return type;
    }

    public Status getStatus() {
        return status;
    }

    public void approve() {
        if (status == Status.REJECTED) {
            throw new IllegalStateException("Cannot approve order: order is already rejected (id=" + id + ")");
        }
        this.status = Status.APPROVED;
    }

    public void reject() {
        if (status == Status.APPROVED) {
            throw new IllegalStateException("Cannot reject order: order is already approved (id=" + id + ")");
        }
        this.status = Status.REJECTED;
    }
}

