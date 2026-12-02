package nl.suriani.ddd_training.core.domain.model;

import java.util.Optional;

public record Student(StudentId studentId, ContactInfo contactInfo) {
    public Student {
        Guards.notNull(studentId, "Student ID");
        Guards.notNull(contactInfo, "Contact info");
    }
}
