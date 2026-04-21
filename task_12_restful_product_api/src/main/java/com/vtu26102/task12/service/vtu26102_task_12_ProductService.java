// Task 12: RESTful Product API | Aim: Service layer for product operations
package com.vtu26102.task12.service;

import com.vtu26102.task12.entity.vtu26102_task_12_Product;
import com.vtu26102.task12.repository.vtu26102_task_12_ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class vtu26102_task_12_ProductService {

    @Autowired
    private vtu26102_task_12_ProductRepository repo;

    public List<vtu26102_task_12_Product> findAll() { return repo.findAll(); }

    public vtu26102_task_12_Product findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public List<vtu26102_task_12_Product> findByCategory(String cat) { return repo.findByCategory(cat); }

    public vtu26102_task_12_Product save(vtu26102_task_12_Product p) { return repo.save(p); }

    public vtu26102_task_12_Product update(Long id, vtu26102_task_12_Product updated) {
        vtu26102_task_12_Product p = findById(id);
        p.setName(updated.getName());
        p.setCategory(updated.getCategory());
        p.setPrice(updated.getPrice());
        p.setStock(updated.getStock());
        return repo.save(p);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
