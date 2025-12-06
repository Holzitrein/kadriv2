package com.example.kadryclean.domain.port;

import com.example.kadryclean.domain.entity.Employee;
import java.util.List;

public interface ListEmployeesUseCase {
    List<Employee> listAll();
}

