package com.shreyas.aegisops.service;

import com.shreyas.aegisops.entity.Incident;
import com.shreyas.aegisops.entity.Notification;
import com.shreyas.aegisops.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;


    // =========================================================
    // CREATE NOTIFICATION
    // =========================================================

    public Notification createNotification(Incident incident) {

        Notification notification =
                new Notification();

        notification.setIncidentId(
                incident.getId()
        );

        notification.setTitle(
                "Critical Incident Detected"
        );

        notification.setMessage(
                "API Server Error detected on "
                        + incident.getEndpoint()
        );

        notification.setSeverity(
                incident.getSeverity().name()
        );

        notification.setRead(false);

        notification.setCreatedAt(
                LocalDateTime.now()
        );

        return notificationRepository.save(
                notification
        );
    }


    // =========================================================
    // GET ALL NOTIFICATIONS
    // =========================================================

    public List<Notification> getAllNotifications() {

        return notificationRepository.findAll();
    }


    // =========================================================
    // GET UNREAD NOTIFICATIONS
    // =========================================================

    public List<Notification> getUnreadNotifications() {

        return notificationRepository.findByReadFalse();
    }


    // =========================================================
    // MARK AS READ
    // =========================================================

    public Notification markAsRead(String id) {

        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Notification not found"
                                )
                        );

        notification.setRead(true);

        return notificationRepository.save(
                notification
        );
    }
}