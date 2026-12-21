package nl.suriani.ddd_training.core.application.ports;

import nl.suriani.ddd_training.core.domain.model.Student;

import java.util.Optional;

public interface StudentRepository {
    Optional<Student> findById(String studentId);

}
