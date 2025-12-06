package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Order;
import com.example.kadryclean.domain.port.ApproveOrderUseCase;
import com.example.kadryclean.domain.port.OrderRepository;

public class ApproveOrderInteractor implements ApproveOrderUseCase {
    private final OrderRepository orderRepository;

    public ApproveOrderInteractor(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void approve(int orderId) {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found: id=" + orderId);
        }
        order.approve();
        orderRepository.save(order);
    }
}

