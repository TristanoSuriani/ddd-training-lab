package nl.suriani.ddd_training.core.domain.model;

import java.util.Optional;

public record Teacher(TeacherId teacherId, ContactInfo contactInfo) {
    public Teacher {
        Guards.notNull(teacherId, "Teacher ID");
        Guards.notNull(contactInfo, "Contact info");
    }
}
