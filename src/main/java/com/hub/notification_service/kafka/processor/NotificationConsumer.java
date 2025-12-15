package com.hub.notification_service.kafka.processor;

import com.hub.notification_service.kafka.event.OrderPaidEvent;
import com.hub.notification_service.kafka.event.EnrollmentCompletedEvent;
import com.hub.notification_service.model.dto.ContentPostDto;
import com.hub.notification_service.model.dto.NotificationPostDto;
import com.hub.notification_service.model.enumeration.NotificationStatus;
import com.hub.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationService notificationService;
    @Bean
    public Consumer<OrderPaidEvent> sendSuccessOrderNotification() {
        return event -> {
            log.info("📩 Received OrderPaidEvent: {}", event);
            ContentPostDto content = new ContentPostDto(
                    "Khóa học của bạn đã thanh toán thành công. Order ID: " + event.orderId()
            );
            NotificationPostDto notification = new NotificationPostDto(
                    event.studentId(),
                    content,
                    NotificationStatus.SENT
            );
            notificationService.sendNotification(notification);
        };
    }

    @Bean
    public Consumer<EnrollmentCompletedEvent> sendEnrollmentSuccessNotification() {
        return event -> {
            log.info("🎓 Received EnrollmentCompletedEvent: {}", event);
            ContentPostDto content = new ContentPostDto("Bạn đã đăng ký thành công khóa học của mình!");
            NotificationPostDto notification = new NotificationPostDto(
                    event.studentId(),
                    content,
                    NotificationStatus.SENT
            );
            notificationService.sendNotification(notification);
        };
    }
}
