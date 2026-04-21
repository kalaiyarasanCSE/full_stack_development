// Task 8: Spring Core Employee Management | Aim: Bootstrap Spring context and run employee operations
package com.vtu26102.task8;

import com.vtu26102.task8.entity.vtu26102_task_8_Employee;
import com.vtu26102.task8.service.vtu26102_task_8_EmployeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.vtu26102.task8")
public class vtu26102_task_8_MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                 new AnnotationConfigApplicationContext(vtu26102_task_8_MainApp.class)) {

            vtu26102_task_8_EmployeeService service = ctx.getBean(vtu26102_task_8_EmployeeService.class);

            service.addEmployee(new vtu26102_task_8_Employee(1, "Alice", "Engineering", 75000));
            service.addEmployee(new vtu26102_task_8_Employee(2, "Bob", "HR", 55000));
            service.addEmployee(new vtu26102_task_8_Employee(3, "Carol", "Finance", 65000));

            System.out.println("\n--- All Employees ---");
            service.printAll();

            System.out.println("\n--- Find by ID 2 ---");
            service.findById(2).ifPresent(System.out::println);
        }
    }
}
