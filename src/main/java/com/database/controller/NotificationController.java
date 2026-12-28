package com.database.controller;


import com.database.common.config.FirebaseNotificationService;
import com.database.dto.NotificationRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final FirebaseNotificationService notificationService;

    public NotificationController(
            FirebaseNotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/test")
    public String sendTestNotification(@RequestBody NotificationRequest request) throws Exception {
        return notificationService.sendNotification(request.getToken(), request.getTitle(), request.getBody());
    }
}
