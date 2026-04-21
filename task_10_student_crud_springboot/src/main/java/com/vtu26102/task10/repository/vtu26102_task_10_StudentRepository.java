// Task 10: Student CRUD using Spring Boot | Aim: JPA repository for student data access
package com.vtu26102.task10.repository;

import com.vtu26102.task10.entity.vtu26102_task_10_Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface vtu26102_task_10_StudentRepository extends JpaRepository<vtu26102_task_10_Student, Long> {
    List<vtu26102_task_10_Student> findByBranch(String branch);
    List<vtu26102_task_10_Student> findBySemester(int semester);
}
