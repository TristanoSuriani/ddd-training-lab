package nl.suriani.ddd_training.core.application.ports;

import nl.suriani.ddd_training.core.domain.model.Enrollment;

import java.util.Optional;

public interface AvailabilityClient {
    void notifyEnrollmentRequested(Enrollment enrollment);
}
