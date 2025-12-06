package com.example.kadryclean.usecase;

import com.example.kadryclean.domain.entity.Employee;
import com.example.kadryclean.domain.port.AddEmployeeUseCase;
import com.example.kadryclean.domain.port.EmployeeRepository;

public class AddEmployeeInteractor implements AddEmployeeUseCase {
    private final EmployeeRepository employeeRepository;
    private int idCounter = 1;

    public AddEmployeeInteractor(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void add(String fullName, String position) {
        Employee employee = new Employee(idCounter++, fullName, position);
        employeeRepository.save(employee);
    }
}

