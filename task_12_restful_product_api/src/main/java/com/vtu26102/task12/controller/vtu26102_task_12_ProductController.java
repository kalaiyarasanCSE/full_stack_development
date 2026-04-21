// Task 12: RESTful Product API | Aim: Full REST API with proper HTTP methods and status codes
package com.vtu26102.task12.controller;

import com.vtu26102.task12.entity.vtu26102_task_12_Product;
import com.vtu26102.task12.service.vtu26102_task_12_ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class vtu26102_task_12_ProductController {

    @Autowired
    private vtu26102_task_12_ProductService service;

    // GET all products
    @GetMapping
    public ResponseEntity<List<vtu26102_task_12_Product>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<vtu26102_task_12_Product> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // GET by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<vtu26102_task_12_Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.findByCategory(category));
    }

    // POST create
    @PostMapping
    public ResponseEntity<vtu26102_task_12_Product> create(@Valid @RequestBody vtu26102_task_12_Product p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(p));
    }

    // PUT update
    @PutMapping("/{id}")
    public ResponseEntity<vtu26102_task_12_Product> update(@PathVariable Long id,
                                                           @Valid @RequestBody vtu26102_task_12_Product p) {
        return ResponseEntity.ok(service.update(id, p));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
