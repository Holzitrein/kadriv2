package com.example.kadryclean.domain.port;

import com.example.kadryclean.domain.entity.Order;
import java.util.List;

public interface OrderRepository {
    void save(Order order);
    Order findById(int id);
    List<Order> findAll();
}

