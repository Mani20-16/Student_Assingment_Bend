package com.student_assignment_db.controller;

import com.student_assignment_db.model.Submission;
import com.student_assignment_db.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin("*")
public class SubmissionController {

    @Autowired
    private SubmissionService service;

    // ✅ SUBMIT (FIXES NULL ISSUE)
    @PostMapping
    public Submission submit(@RequestBody Submission submission) {
        return service.submit(submission);
    }

    // ✅ TEACHER VIEW
    @GetMapping("/assignment/{id}")
    public List<Submission> getByAssignment(@PathVariable Long id) {
        return service.getByAssignment(id);
    }

    // ✅ STUDENT VIEW
    @GetMapping("/student/{email}")
    public List<Submission> getByStudent(@PathVariable String email) {
        return service.getByStudent(email);
    }

    // ✅ GRADE
    @PutMapping("/grade/{id}")
    public Submission grade(@PathVariable Long id, @RequestParam Integer grade) {
        return service.gradeSubmission(id, grade);
    }
}