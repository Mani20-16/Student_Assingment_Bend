package com.student_assignment_db.service;

import com.student_assignment_db.model.Submission;
import com.student_assignment_db.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository repo;

    // SAVE
    public Submission save(Submission submission) {
        return repo.save(submission);
    }

    public List<Submission> getAllSubmissions() {
        return repo.findAll();
    }

    public List<Submission> getByAssignment(Long assignmentId) {
        return repo.findByAssignmentId(assignmentId);
    }

    public List<Submission> getByStudent(String email) {
        return repo.findByStudentEmail(email);
    }

    public Submission gradeSubmission(Long id, Integer grade, String feedback) {
        Submission sub = repo.findById(id).orElseThrow();
        sub.setGrade(grade);
        sub.setFeedback(feedback);
        sub.setStatus("graded");
        return repo.save(sub);
    }

    public Double getAverageGrade(String email) {
        List<Submission> subs = repo.findByStudentEmail(email);
        return subs.stream()
                .filter(s -> s.getGrade() != null)
                .mapToInt(Submission::getGrade)
                .average()
                .orElse(0.0);
    }

    public void deleteSubmission(Long id) {
        repo.deleteById(id);
    }

    public Optional<Submission> getById(Long id) {
        return repo.findById(id);
    }
}