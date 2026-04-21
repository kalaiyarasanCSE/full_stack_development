// Task 9: Spring MVC Employee Details | Aim: Service layer for employee operations
package com.vtu26102.task9.service;

import com.vtu26102.task9.entity.vtu26102_task_9_Employee;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class vtu26102_task_9_EmployeeService {
    private final Map<Integer, vtu26102_task_9_Employee> store = new HashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1);

    public List<vtu26102_task_9_Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    public void save(vtu26102_task_9_Employee emp) {
        if (emp.getId() == 0) emp.setId(counter.getAndIncrement());
        store.put(emp.getId(), emp);
    }

    public void deleteById(int id) { store.remove(id); }
}
