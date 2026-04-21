// Task 12: RESTful Product API | Aim: JPA repository for product data access
package com.vtu26102.task12.repository;

import com.vtu26102.task12.entity.vtu26102_task_12_Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface vtu26102_task_12_ProductRepository extends JpaRepository<vtu26102_task_12_Product, Long> {
    List<vtu26102_task_12_Product> findByCategory(String category);
}
