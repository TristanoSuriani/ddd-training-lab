package nl.suriani.ddd_training.core.domain.model;

public record LastName(String value) {
    public LastName {
        Guards.notNull(value, "First name");
        Guards.notEmpty(value, "First name");

    }
}
