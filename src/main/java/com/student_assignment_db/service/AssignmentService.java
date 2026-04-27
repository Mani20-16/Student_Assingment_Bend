package com.student_assignment_db.service;

import com.student_assignment_db.model.Assignment;
import com.student_assignment_db.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository repo;

    public Assignment create(Assignment assignment) {
        return repo.save(assignment);
    }

    public List<Assignment> getAll() {
        return repo.findByCreatedByIsNotNull();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
