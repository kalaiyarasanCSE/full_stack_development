// Task 9: Spring MVC Employee Details | Aim: MVC Controller to handle employee CRUD requests
package com.vtu26102.task9.controller;

import com.vtu26102.task9.entity.vtu26102_task_9_Employee;
import com.vtu26102.task9.service.vtu26102_task_9_EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class vtu26102_task_9_EmployeeController {

    @Autowired
    private vtu26102_task_9_EmployeeService employeeService;

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.findAll());
        return "employee-list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("employee", new vtu26102_task_9_Employee());
        return "employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute vtu26102_task_9_Employee employee) {
        employeeService.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteById(id);
        return "redirect:/employees";
    }
}
