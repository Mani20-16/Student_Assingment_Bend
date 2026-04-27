package com.student_assignment_db.repository;

import com.student_assignment_db.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    // ✅ NEW METHOD (IMPORTANT)
    List<Assignment> findByCreatedByIsNotNull();

}