package nl.suriani.ddd_training.core.application.ports;

import nl.suriani.ddd_training.core.domain.model.Enrollment;

import java.util.Optional;

public interface EnrollmentRepository {
    Optional<Enrollment> findById(String enrollmentId);
    Optional<Enrollment> findActiveByCourseIdAndStudentId(String courseId, String studentId);
    void save(Enrollment enrollment);
}
