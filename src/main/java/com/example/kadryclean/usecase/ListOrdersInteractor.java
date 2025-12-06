package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Order;
import com.example.kadryclean.domain.port.ListOrdersUseCase;
import com.example.kadryclean.domain.port.OrderRepository;

import java.util.List;

public class ListOrdersInteractor implements ListOrdersUseCase {
    private final OrderRepository orderRepository;

    public ListOrdersInteractor(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> listAll() {
        return orderRepository.findAll();
    }
}

