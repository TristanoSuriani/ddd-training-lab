package nl.suriani.ddd_training.core.domain.model;

import java.util.UUID;

public record EnrollmentId(UUID value) {

    public EnrollmentId {
        Guards.notNull(value, "Enrollment ID");
    }
}
