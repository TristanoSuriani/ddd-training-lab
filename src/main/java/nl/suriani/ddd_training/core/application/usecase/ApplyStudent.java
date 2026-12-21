package nl.suriani.ddd_training.core.application.usecase;

import nl.suriani.ddd_training.core.application.command.ApplyStudentCommand;
import nl.suriani.ddd_training.core.application.exception.CannotEnrollStudent;
import nl.suriani.ddd_training.core.application.ports.AvailabilityClient;
import nl.suriani.ddd_training.core.application.ports.EnrollmentRepository;
import nl.suriani.ddd_training.core.domain.model.*;

import java.util.Optional;
import java.util.UUID;

public class ApplyStudent {
    private final EnrollmentRepository enrollmentRepository;
    private final AvailabilityClient availabilityClient;

    public ApplyStudent(EnrollmentRepository enrollmentRepository, AvailabilityClient availabilityClient) {
        this.enrollmentRepository = enrollmentRepository;
        this.availabilityClient = availabilityClient;
    }

    public void execute(ApplyStudentCommand command) {
        var maybeEnrollment = enrollmentRepository.findActiveByCourseIdAndStudentId(command.courseId(), command.studentId());
        if (maybeEnrollment.isPresent()) {
            throw new CannotEnrollStudent("Student with ID " + command.studentId() + " is already enrolled.");
        }

        // (event: StudentApplied)
        // volgende state
        var student = new Student(new StudentId(UUID.fromString(command.studentId())),
                new ContactInfo(new FirstName(command.firstname()), new LastName(command.lastname())));

        var waitingForAvailabilityEnrollment = new Enrollment(new EnrollmentId(UUID.fromString(command.enrollmentId())),
                new CourseId(UUID.fromString(command.courseId())),
                student,
                EnrollmentStatus.WAITING_FOR_AVAILABILITY,
                Optional.empty(),
                Optional.empty(),
                Optional.empty());

        enrollmentRepository.save(waitingForAvailabilityEnrollment);
        availabilityClient.notifyEnrollmentRequested(waitingForAvailabilityEnrollment);
    }
}
