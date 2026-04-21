// Task 10: Student CRUD using Spring Boot | Aim: Service layer for student CRUD operations
package com.vtu26102.task10.service;

import com.vtu26102.task10.entity.vtu26102_task_10_Student;
import com.vtu26102.task10.repository.vtu26102_task_10_StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class vtu26102_task_10_StudentService {

    @Autowired
    private vtu26102_task_10_StudentRepository repo;

    public List<vtu26102_task_10_Student> getAll() { return repo.findAll(); }

    public vtu26102_task_10_Student getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    public vtu26102_task_10_Student save(vtu26102_task_10_Student s) { return repo.save(s); }

    public vtu26102_task_10_Student update(Long id, vtu26102_task_10_Student updated) {
        vtu26102_task_10_Student existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setBranch(updated.getBranch());
        existing.setSemester(updated.getSemester());
        return repo.save(existing);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
