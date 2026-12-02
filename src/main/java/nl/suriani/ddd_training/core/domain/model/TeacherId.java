package nl.suriani.ddd_training.core.domain.model;

import java.util.UUID;

public record TeacherId(UUID value) {

    public TeacherId {
        Guards.notNull(value, "Student ID");
    }
}
