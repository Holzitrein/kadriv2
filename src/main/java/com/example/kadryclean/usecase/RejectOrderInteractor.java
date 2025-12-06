package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Order;
import com.example.kadryclean.domain.port.OrderRepository;
import com.example.kadryclean.domain.port.RejectOrderUseCase;

public class RejectOrderInteractor implements RejectOrderUseCase {
    private final OrderRepository orderRepository;

    public RejectOrderInteractor(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void reject(int orderId) {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found: id=" + orderId);
        }
        order.reject();
        orderRepository.save(order);
    }
}

