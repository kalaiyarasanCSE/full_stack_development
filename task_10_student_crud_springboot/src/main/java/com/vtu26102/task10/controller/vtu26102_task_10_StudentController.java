// Task 10: Student CRUD using Spring Boot | Aim: REST controller for student CRUD
package com.vtu26102.task10.controller;

import com.vtu26102.task10.entity.vtu26102_task_10_Student;
import com.vtu26102.task10.service.vtu26102_task_10_StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class vtu26102_task_10_StudentController {

    @Autowired
    private vtu26102_task_10_StudentService service;

    @GetMapping
    public List<vtu26102_task_10_Student> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<vtu26102_task_10_Student> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<vtu26102_task_10_Student> create(@Valid @RequestBody vtu26102_task_10_Student s) {
        return ResponseEntity.status(201).body(service.save(s));
    }

    @PutMapping("/{id}")
    public ResponseEntity<vtu26102_task_10_Student> update(@PathVariable Long id,
                                                           @Valid @RequestBody vtu26102_task_10_Student s) {
        return ResponseEntity.ok(service.update(id, s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
