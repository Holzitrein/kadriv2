package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Employee;
import com.example.kadryclean.domain.port.EmployeeRepository;
import com.example.kadryclean.domain.port.ListEmployeesUseCase;

import java.util.List;

public class ListEmployeesInteractor implements ListEmployeesUseCase {
    private final EmployeeRepository employeeRepository;

    public ListEmployeesInteractor(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> listAll() {
        return employeeRepository.findAll();
    }
}

