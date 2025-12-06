package com.example.kadryclean.domain.port;

import com.example.kadryclean.domain.entity.Employee;
import java.util.List;

public interface EmployeeRepository {
    void save(Employee employee);
    Employee findById(int id);
    List<Employee> findAll();
}

