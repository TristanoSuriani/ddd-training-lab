package nl.suriani.ddd_training.core.application.usecase;

import nl.suriani.ddd_training.core.application.command.ApplyStudentCommand;
import nl.suriani.ddd_training.core.application.exception.CannotEnrollStudent;
import nl.suriani.ddd_training.core.application.ports.AvailabilityClient;
import nl.suriani.ddd_training.core.application.ports.EnrollmentRepository;
import nl.suriani.ddd_training.core.domain.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplyStudentTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private AvailabilityClient availabilityClient;

    @InjectMocks
    private ApplyStudent applyStudent;

    @Captor
    ArgumentCaptor<Enrollment> enrollmentCaptor;

    @Test
    void studentAlreadyApplied_fail() {
        var enrollmentId = UUID.randomUUID();
        var correlationId = UUID.randomUUID();
        var courseId = UUID.randomUUID();
        var studentId = UUID.randomUUID();
        var firstname = "Sadek";
        var lastname = "Al-Gersani";

        var command = new ApplyStudentCommand(enrollmentId.toString(),
            correlationId.toString(),
            courseId.toString(),
            studentId.toString(),
            firstname,
            lastname);


        when(enrollmentRepository.findActiveByCourseIdAndStudentId(courseId.toString(), studentId.toString()))
                .thenReturn(Optional.of(new Enrollment(new EnrollmentId(enrollmentId),
                        new CourseId(courseId),
                        new Student(new StudentId(studentId), new ContactInfo(new FirstName(firstname), new LastName(lastname))),
                        EnrollmentStatus.WAITING_FOR_AVAILABILITY,
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty())));

        assertThrows(CannotEnrollStudent.class, () -> applyStudent.execute(command));
    }

    @Test
    void studentCanApply_ok() {
        var enrollmentId = UUID.randomUUID();
        var correlationId = UUID.randomUUID();
        var courseId = UUID.randomUUID();
        var studentId = UUID.randomUUID();
        var firstname = "Sadek";
        var lastname = "Al-Gersani";

        var command = new ApplyStudentCommand(enrollmentId.toString(),
                correlationId.toString(),
                courseId.toString(),
                studentId.toString(),
                firstname,
                lastname);


        when(enrollmentRepository.findActiveByCourseIdAndStudentId(courseId.toString(), studentId.toString()))
                .thenReturn(Optional.empty());

        applyStudent.execute(command);

        verify(enrollmentRepository, times(1)).save(enrollmentCaptor.capture());
        verify(availabilityClient, times(1)).notifyEnrollmentRequested(enrollmentCaptor.capture());

        var enrollment = enrollmentCaptor.getValue();

        assertAll(
                () -> assertEquals(enrollmentId, enrollment.enrollmentId().value()),
                () -> assertEquals(courseId, enrollment.courseId().value()),
                () -> assertEquals(studentId, enrollment.student().studentId().value()),
                () -> assertEquals(firstname, enrollment.student().contactInfo().firstName().value()),
                () -> assertEquals(lastname, enrollment.student().contactInfo().lastName().value()),
                () -> assertEquals(EnrollmentStatus.WAITING_FOR_AVAILABILITY, enrollment.status()),
                () -> assertTrue(enrollment.availability().isEmpty()),
                () -> assertTrue(enrollment.cancellationDate().isEmpty()),
                () -> assertTrue(enrollment.enrollmentDate().isEmpty())
        );
    }
}