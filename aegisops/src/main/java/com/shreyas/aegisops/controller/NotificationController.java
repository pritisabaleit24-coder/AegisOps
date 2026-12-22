package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.entity.Notification;
import com.shreyas.aegisops.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;


    // =========================================================
    // GET ALL NOTIFICATIONS
    // =========================================================

    @GetMapping
    public List<Notification> getAllNotifications() {

        return notificationService.getAllNotifications();
    }


    // =========================================================
    // GET UNREAD NOTIFICATIONS
    // =========================================================

    @GetMapping("/unread")
    public List<Notification> getUnreadNotifications() {

        return notificationService.getUnreadNotifications();
    }


    // =========================================================
    // MARK NOTIFICATION AS READ
    // =========================================================

    @PutMapping("/{id}/read")
    public Notification markAsRead(
            @PathVariable String id
    ) {

        return notificationService.markAsRead(id);
    }
}