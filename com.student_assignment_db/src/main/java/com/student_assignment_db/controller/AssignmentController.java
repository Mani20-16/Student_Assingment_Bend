package com.student_assignment_db.controller;

import com.student_assignment_db.model.Assignment;
import com.student_assignment_db.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin("*")
public class AssignmentController {

    @Autowired
    private AssignmentService service;

    @PostMapping
    public Assignment create(@RequestBody Assignment assignment) {

        // ✅ Set teacher automatically
        assignment.setCreatedBy("teacher@gmail.com");

        return service.create(assignment);
    }

    @GetMapping
    public List<Assignment> getAll() {
        return service.getAll(); // ✅ filtered data
    }
}