package com.student_assignment_db.controller;

import com.student_assignment_db.model.Submission;
import com.student_assignment_db.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin("*")
public class SubmissionController {

    @Autowired
    private SubmissionService service;

    // ✅ SIMPLE JSON SUBMIT (NO FILE UPLOAD)
    @PostMapping
    public Submission submit(@RequestBody Submission submission) {
        submission.setStatus("submitted");
        return service.save(submission);
    }

    // GET ALL
    @GetMapping("/all")
    public List<Submission> getAll() {
        return service.getAllSubmissions();
    }

    // GET BY ASSIGNMENT
    @GetMapping("/assignment/{id}")
    public List<Submission> getByAssignment(@PathVariable Long id) {
        return service.getByAssignment(id);
    }

    // GET BY STUDENT
    @GetMapping("/student/{email}")
    public List<Submission> getByStudent(@PathVariable String email) {
        return service.getByStudent(email);
    }

    // AVERAGE
    @GetMapping("/average/{email}")
    public Map<String, Double> getAverage(@PathVariable String email) {
        return Map.of("average", service.getAverageGrade(email));
    }

    // GRADE
    @PutMapping("/grade/{id}")
    public Submission grade(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Integer grade = (Integer) body.get("grade");
        String feedback = (String) body.getOrDefault("feedback", "");
        return service.gradeSubmission(id, grade, feedback);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.deleteSubmission(id);
        return Map.of("message", "Deleted successfully.");
    }
}