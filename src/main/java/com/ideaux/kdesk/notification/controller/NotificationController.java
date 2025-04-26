package com.ideaux.kdesk.notification.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.ideaux.kdesk.notification.entity.DeviceToken;
import com.ideaux.kdesk.notification.model.NotificationDto;
import com.ideaux.kdesk.notification.model.NotificationRequest;
import com.ideaux.kdesk.notification.repository.DeviceRepository;
import com.ideaux.kdesk.notification.service.PushNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private PushNotificationService pushNotificationService;



    @PostMapping("/send")
    public ResponseEntity<NotificationDto> sendNotification(@RequestBody NotificationRequest request) {

        return ResponseEntity.ok(pushNotificationService.createNotification(request));
    }

    @GetMapping("/{userId}")
    public List<NotificationDto> getAllNotificationsForUser(@PathVariable UUID userId){

        return pushNotificationService.getNotificationsForUser(userId);
    }

    @PutMapping("/read/{notificationId}")
    public NotificationDto markAsRead(@PathVariable UUID notificationId){
        return pushNotificationService.markAsRead(notificationId);
    }
}
