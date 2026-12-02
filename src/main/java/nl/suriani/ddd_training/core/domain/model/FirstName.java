package nl.suriani.ddd_training.core.domain.model;

import java.util.Objects;

public record FirstName(String value) {
    public FirstName {
        Guards.notNull(value, "First name");
        Guards.notEmpty(value, "First name");

    }
}
