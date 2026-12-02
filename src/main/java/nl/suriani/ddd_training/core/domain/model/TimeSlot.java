package nl.suriani.ddd_training.core.domain.model;

import java.time.Duration;
import java.time.LocalDateTime;

public record TimeSlot(LocalDateTime startDateTime, Duration duration) {

    public TimeSlot {
        Guards.notNull(startDateTime, "Start date and time");
        Guards.notNull(duration, "Duration");
    }
}
