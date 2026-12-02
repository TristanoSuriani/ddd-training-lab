package nl.suriani.ddd_training.core.domain.model;

public record MiddleName(String value) {
    public MiddleName {
        Guards.notNull(value, "First name");
        Guards.notEmpty(value, "First name");

    }
}
