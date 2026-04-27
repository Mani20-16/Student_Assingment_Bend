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
        // createdBy comes from frontend (logged-in teacher's email)
        return service.create(assignment);
    }

    @GetMapping
    public List<Assignment> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
