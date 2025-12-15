package com.hub.notification_service.controller;

import com.hub.notification_service.model.dto.ContentDetailGetDto;
import com.hub.notification_service.model.dto.NotificationPostDto;
import com.hub.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping("storefront/notifications")
    public List<NotificationPostDto> getNotifications(@RequestParam String recipient) {
        return notificationService.getNotificationsByUser(recipient);
    }

    @GetMapping("storefront/notifications/{id}")
    public ContentDetailGetDto viewNotification(@PathVariable Long id) {
        return notificationService.viewNotificationContent(id);
    }
}
