package nl.suriani.ddd_training.core.domain.model;

import java.util.UUID;

public record CourseId(UUID value) {

    public CourseId {
        Guards.notNull(value, "Enrollment ID");
    }
}
