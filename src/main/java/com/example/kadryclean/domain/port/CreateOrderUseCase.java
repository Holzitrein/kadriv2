package com.example.kadryclean.domain.port;

import com.example.kadryclean.domain.entity.Order;

public interface CreateOrderUseCase {
    void create(int employeeId, Order.Type type);
}

