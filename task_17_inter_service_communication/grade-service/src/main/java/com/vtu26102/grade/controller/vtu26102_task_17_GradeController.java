// Task 17: Inter-service REST Communication | Aim: Call student-service from grade-service
package com.vtu26102.grade.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
@RequestMapping("/api/grades")
public class vtu26102_task_17_GradeController {

    @Autowired
    private RestTemplate restTemplate;

    // Calls student-service to get student info, then attaches grade
    @GetMapping("/student/{studentId}")
    public Map<String, Object> getStudentGrade(@PathVariable int studentId) {
        // Inter-service call using service name (load-balanced)
        Map<?, ?> student = restTemplate.getForObject(
            "http://student-service/api/students/" + studentId, Map.class);

        Map<String, Object> result = new HashMap<>();
        result.put("student", student);
        result.put("grade", "A");
        result.put("marks", 92);
        result.put("subject", "Data Structures");
        return result;
    }
}
