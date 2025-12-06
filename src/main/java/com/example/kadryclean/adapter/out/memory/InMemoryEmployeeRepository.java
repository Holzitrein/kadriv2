package com.example.kadryclean.adapter.out.memory;

import com.example.kadryclean.domain.entity.Employee;
import com.example.kadryclean.domain.port.EmployeeRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryEmployeeRepository implements EmployeeRepository {
    private final Map<Integer, Employee> employees = new HashMap<>();

    @Override
    public void save(Employee employee) {
        employees.put(employee.getId(), employee);
    }

    @Override
    public Employee findById(int id) {
        return employees.get(id);
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }
}

