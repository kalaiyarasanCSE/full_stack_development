// Task 14: Microservices Architecture | Aim: Student service REST controller
package com.vtu26102.student.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/students")
public class vtu26102_task_14_StudentController {

    private final List<Map<String, Object>> students = new ArrayList<>(List.of(
        Map.of("id", 1, "name", "Alice", "branch", "CSE"),
        Map.of("id", 2, "name", "Bob", "branch", "ECE")
    ));

    @GetMapping
    public List<Map<String, Object>> getAll() { return students; }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable int id) {
        return students.stream()
            .filter(s -> s.get("id").equals(id))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}
