package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Order;
import com.example.kadryclean.domain.port.CreateOrderUseCase;
import com.example.kadryclean.domain.port.OrderRepository;

public class CreateOrderInteractor implements CreateOrderUseCase {
    private final OrderRepository orderRepository;
    private int idCounter = 1;

    public CreateOrderInteractor(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void create(int employeeId, Order.Type type) {
        Order order = new Order(idCounter++, employeeId, type);
        orderRepository.save(order);
    }
}

