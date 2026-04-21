// Task 11: Spring Data JPA | Aim: Repository with derived and JPQL queries
package com.vtu26102.task11.repository;

import com.vtu26102.task11.entity.vtu26102_task_11_Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface vtu26102_task_11_ProductRepository extends JpaRepository<vtu26102_task_11_Product, Long> {

    // Derived query
    List<vtu26102_task_11_Product> findByCategory(String category);

    // JPQL query
    @Query("SELECT p FROM vtu26102_task_11_Product p WHERE p.price <= :maxPrice ORDER BY p.price ASC")
    List<vtu26102_task_11_Product> findAffordable(@Param("maxPrice") BigDecimal maxPrice);

    // Native query
    @Query(value = "SELECT * FROM products WHERE stock > 0", nativeQuery = true)
    List<vtu26102_task_11_Product> findInStock();
}
