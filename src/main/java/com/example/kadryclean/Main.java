package com.example.kadryclean;

import com.example.kadryclean.adapter.in.console.ConsoleController;
import com.example.kadryclean.adapter.out.memory.InMemoryEmployeeRepository;
import com.example.kadryclean.adapter.out.memory.InMemoryOrderRepository;
import com.example.kadryclean.domain.port.*;
import com.example.kadryclean.usecase.*;

public class Main {
    public static void main(String[] args) {
        EmployeeRepository employeeRepo = new InMemoryEmployeeRepository();
        OrderRepository orderRepo = new InMemoryOrderRepository();

        AddEmployeeUseCase addEmp = new AddEmployeeInteractor(employeeRepo);
        ListEmployeesUseCase listEmp = new ListEmployeesInteractor(employeeRepo);
        CreateOrderUseCase createOrder = new CreateOrderInteractor(orderRepo);
        ListOrdersUseCase listOrders = new ListOrdersInteractor(orderRepo);
        ApproveOrderUseCase approveOrder = new ApproveOrderInteractor(orderRepo);
        RejectOrderUseCase rejectOrder = new RejectOrderInteractor(orderRepo);

        ConsoleController controller = new ConsoleController(
                addEmp,
                listEmp,
                createOrder,
                listOrders,
                approveOrder,
                rejectOrder
        );

        controller.run();
    }
}

