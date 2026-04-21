// Task 14: Microservices Architecture | Aim: Course service REST controller
package com.vtu26102.course.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class vtu26102_task_14_CourseController {

    private final List<Map<String, Object>> courses = new ArrayList<>(List.of(
        Map.of("id", 1, "name", "Data Structures", "credits", 4),
        Map.of("id", 2, "name", "Operating Systems", "credits", 3)
    ));

    @GetMapping
    public List<Map<String, Object>> getAll() { return courses; }
}
