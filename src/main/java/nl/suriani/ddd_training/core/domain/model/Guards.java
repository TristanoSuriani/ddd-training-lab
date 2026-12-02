package nl.suriani.ddd_training.core.domain.model;

import nl.suriani.ddd_training.core.domain.exception.DomainValidationException;

import java.util.Optional;

public interface Guards {
    static void notNull(Object value, String name) {
        if (value == null) {
            throw new DomainValidationException(name + " cannot be null");
        }
    }

    static void notEmpty(String value, String name) {
        if (value == null || value.isEmpty()) {
            throw new DomainValidationException(name + " cannot be empty");
        }
    }

    static void mustNotBeEmpty(Optional<?> optionalValue, String valueName) {
        if (optionalValue.isEmpty()) {
            throw new DomainValidationException(valueName + " cannot be empty");
        }
    }

    static void mustBeEmpty(Optional<?> optionalValue, String valueName) {
        if (optionalValue.isPresent()) {
            throw new DomainValidationException(valueName + " cannot be empty");
        }
    }
}
