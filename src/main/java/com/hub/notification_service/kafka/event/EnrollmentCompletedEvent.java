package com.hub.notification_service.kafka.event;
import java.util.List;
public record EnrollmentCompletedEvent(
        String studentId,
        List<Long> courseIds
) {
}
