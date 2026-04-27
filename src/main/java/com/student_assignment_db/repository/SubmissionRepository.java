package com.student_assignment_db.repository;

import com.student_assignment_db.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByAssignmentId(Long assignmentId);

    List<Submission> findByStudentEmail(String email);

    void deleteByAssignmentId(Long assignmentId);
}