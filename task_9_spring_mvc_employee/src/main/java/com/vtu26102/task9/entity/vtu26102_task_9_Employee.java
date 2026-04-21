// Task 9: Spring MVC Employee Details | Aim: Employee model for MVC layer
package com.vtu26102.task9.entity;

public class vtu26102_task_9_Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public vtu26102_task_9_Employee() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
