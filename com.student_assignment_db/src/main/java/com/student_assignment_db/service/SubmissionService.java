package com.student_assignment_db.service;

import com.student_assignment_db.model.Submission;
import com.student_assignment_db.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository repo;

    // SAVE SUBMISSION
    public Submission submit(Submission submission) {
        return repo.save(submission);
    }

    // TEACHER VIEW
    public List<Submission> getByAssignment(Long assignmentId) {
        return repo.findByAssignmentId(assignmentId);
    }

    // STUDENT VIEW
    public List<Submission> getByStudent(String email) {
        return repo.findByStudentEmail(email);
    }

    // GRADE
    public Submission gradeSubmission(Long id, Integer grade) {
        Submission sub = repo.findById(id).orElseThrow();
        sub.setGrade(grade);
        return repo.save(sub);
    }
}