// Task 8: Spring Core Employee Management | Aim: Service layer with business logic
package com.vtu26102.task8.service;

import com.vtu26102.task8.entity.vtu26102_task_8_Employee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class vtu26102_task_8_EmployeeService {

    private final List<vtu26102_task_8_Employee> employees = new ArrayList<>();

    public void addEmployee(vtu26102_task_8_Employee emp) {
        employees.add(emp);
        System.out.println("Added: " + emp);
    }

    public List<vtu26102_task_8_Employee> getAllEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public Optional<vtu26102_task_8_Employee> findById(int id) {
        return employees.stream().filter(e -> e.getId() == id).findFirst();
    }

    public void printAll() {
        employees.forEach(System.out::println);
    }
}
