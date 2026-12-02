package nl.suriani.ddd_training.core.domain.model;

import java.util.UUID;

public record StudentId(UUID value) {

    public StudentId {
        Guards.notNull(value, "Student ID");
    }
}
