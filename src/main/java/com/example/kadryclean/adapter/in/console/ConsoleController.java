package com.example.kadryclean.adapter.in.console;

import com.example.kadryclean.domain.entity.Employee;
import com.example.kadryclean.domain.entity.Order;
import com.example.kadryclean.domain.port.*;

import java.util.List;

public class ConsoleController {
    private final AddEmployeeUseCase addEmployeeUseCase;
    private final ListEmployeesUseCase listEmployeesUseCase;
    private final CreateOrderUseCase createOrderUseCase;
    private final ListOrdersUseCase listOrdersUseCase;
    private final ApproveOrderUseCase approveOrderUseCase;
    private final RejectOrderUseCase rejectOrderUseCase;

    public ConsoleController(
            AddEmployeeUseCase addEmployeeUseCase,
            ListEmployeesUseCase listEmployeesUseCase,
            CreateOrderUseCase createOrderUseCase,
            ListOrdersUseCase listOrdersUseCase,
            ApproveOrderUseCase approveOrderUseCase,
            RejectOrderUseCase rejectOrderUseCase) {
        this.addEmployeeUseCase = addEmployeeUseCase;
        this.listEmployeesUseCase = listEmployeesUseCase;
        this.createOrderUseCase = createOrderUseCase;
        this.listOrdersUseCase = listOrdersUseCase;
        this.approveOrderUseCase = approveOrderUseCase;
        this.rejectOrderUseCase = rejectOrderUseCase;
    }

    public void run() {
        System.out.println("=== Добавление сотрудников ===");
        addEmployeeUseCase.add("Иванов Иван", "Инженер");
        addEmployeeUseCase.add("Петров Пётр", "Аналитик");

        System.out.println("\n=== Список сотрудников ===");
        List<Employee> employees = listEmployeesUseCase.listAll();
        for (Employee employee : employees) {
            System.out.println("[" + employee.getId() + "] " + employee.getFullName() + " (" + employee.getPosition() + ")");
        }

        System.out.println("\n=== Создание приказов ===");
        createOrderUseCase.create(1, Order.Type.HIRING);
        createOrderUseCase.create(2, Order.Type.DISMISSAL);

        System.out.println("\n=== Утверждение приказа id=1 ===");
        approveOrderUseCase.approve(1);

        System.out.println("=== Отклонение приказа id=2 ===");
        rejectOrderUseCase.reject(2);

        System.out.println("\n=== Список приказов ===");
        List<Order> orders = listOrdersUseCase.listAll();
        for (Order order : orders) {
            System.out.println("[ORDER_" + order.getId() + "] EMP_ID=" + order.getEmployeeId() +
                    " | TYPE=" + order.getType() + " | STATUS=" + order.getStatus());
        }
    }
}

