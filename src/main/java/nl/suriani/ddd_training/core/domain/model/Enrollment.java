package nl.suriani.ddd_training.core.domain.model;

import nl.suriani.ddd_training.core.domain.exception.CannotChangeState;

import java.time.LocalDateTime;
import java.util.Optional;

public record Enrollment(EnrollmentId enrollmentId, CourseId courseId, Student student, EnrollmentStatus status,
                         Optional<Availability> availability, Optional<LocalDateTime> cancellationDate,
                         Optional<LocalDateTime> enrollmentDate) {

    public Enrollment {
        Guards.notNull(enrollmentId, "Enrollment ID");
        Guards.notNull(courseId, "Course ID");
        Guards.notNull(student, "Student");
        Guards.notNull(status, "Enrollment status");
        Guards.notNull(availability, "Availability");
        Guards.notNull(cancellationDate, "Cancellation date");
        Guards.notNull(enrollmentDate, "Enrollment date");

        switch (status) {
            case WAITING_FOR_AVAILABILITY -> {
                Guards.mustBeEmpty(availability, "Availability");
                Guards.mustBeEmpty(cancellationDate, "Cancellation date");
                Guards.mustBeEmpty(enrollmentDate, "Enrollment date");
            }
            case AVAILABILITY_RECEIVED -> {
                Guards.mustNotBeEmpty(availability, "Availability");
                Guards.mustBeEmpty(cancellationDate, "Cancellation date");
                Guards.mustBeEmpty(enrollmentDate, "Enrollment date");
            }
            case ENROLLMENT_IN_WAITING_QUEUE -> {
                Guards.mustNotBeEmpty(availability, "Availability");
                Guards.mustBeEmpty(cancellationDate, "Cancellation date");
                Guards.mustBeEmpty(enrollmentDate, "Enrollment date");
            }
            case ENROLLED -> {
                Guards.mustNotBeEmpty(availability, "Availability");
                Guards.mustBeEmpty(cancellationDate, "Cancellation date");
                Guards.mustNotBeEmpty(enrollmentDate, "Enrollment date");
            }
            case ENROLLMENT_CANCELLED -> {
                Guards.mustNotBeEmpty(availability, "Availability");
                Guards.mustNotBeEmpty(cancellationDate, "Cancellation date");
                Guards.mustBeEmpty(enrollmentDate, "Enrollment date");
            }
        }
    }

    public Enrollment toAvailabilityReceived(Availability availability) {
        if (status != EnrollmentStatus.WAITING_FOR_AVAILABILITY && status != EnrollmentStatus.AVAILABILITY_RECEIVED) {
            throw new CannotChangeState("Only enrollments in WAITING_FOR_AVAILABILITY status can be updated to AVAILABILITY_RECEIVED");
        }

        return new Enrollment(enrollmentId, courseId, student, EnrollmentStatus.AVAILABILITY_RECEIVED,
                Optional.of(availability), Optional.empty(), Optional.empty());
    }

    public Enrollment toEnrollmentInWaitingQueue() {
        if (status != EnrollmentStatus.AVAILABILITY_RECEIVED) {
            throw new CannotChangeState("Only enrollments in AVAILABILITY_RECEIVED status can be updated to ENROLLMENT_IN_WAITING_QUEUE");
        }

        return new Enrollment(enrollmentId, courseId, student, EnrollmentStatus.ENROLLMENT_IN_WAITING_QUEUE,
                availability, Optional.empty(), Optional.empty());
    }

    public Enrollment toEnrolled(LocalDateTime enrollmentDate) {
        if (status != EnrollmentStatus.AVAILABILITY_RECEIVED) {
            throw new CannotChangeState("Only enrollments in ENROLLMENT_IN_WAITING_QUEUE status can be updated to ENROLLED");
        }

        return new Enrollment(enrollmentId, courseId, student, EnrollmentStatus.ENROLLED,
                availability, Optional.empty(), Optional.of(enrollmentDate));
    }

    public Enrollment toEnrollmentCancelled(LocalDateTime cancellationDate) {
        if (status != EnrollmentStatus.ENROLLMENT_IN_WAITING_QUEUE
                && status != EnrollmentStatus.AVAILABILITY_RECEIVED
                && status != EnrollmentStatus.WAITING_FOR_AVAILABILITY) {
            throw new CannotChangeState("Only enrollments in ENROLLMENT_IN_WAITING_QUEUE status can be updated to ENROLLMENT_CANCELLED");
        }

        return new Enrollment(enrollmentId, courseId, student, EnrollmentStatus.ENROLLMENT_CANCELLED,
                availability, Optional.of(cancellationDate), Optional.empty());
    }

}
