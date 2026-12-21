package nl.suriani.ddd_training.core.application.command;

import java.util.Objects;

public record ApplyStudentCommand(String enrollmentId, String correlationId, String courseId, String studentId, String firstname, String lastname) {
    public ApplyStudentCommand {
        Objects.requireNonNull(enrollmentId, "enrollmentId cannot be null");
        Objects.requireNonNull(correlationId, "correlationId cannot be null");
        Objects.requireNonNull(courseId, "courseId cannot be null");
        Objects.requireNonNull(studentId, "studentId cannot be null");
        Objects.requireNonNull(firstname, "firstname cannot be null");
        Objects.requireNonNull(lastname, "lastname cannot be null");
    }
}
