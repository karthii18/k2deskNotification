package com.ideaux.kdesk.notification.service;

import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import com.ideaux.kdesk.notification.entity.DeviceToken;
import com.ideaux.kdesk.notification.entity.NotificationEntity;
import com.ideaux.kdesk.notification.exception.RecordNotFoundException;
import com.ideaux.kdesk.notification.model.NotificationDto;
import com.ideaux.kdesk.notification.model.NotificationRequest;
import com.ideaux.kdesk.notification.repository.DeviceRepository;
import com.ideaux.kdesk.notification.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.ideaux.kdesk.notification.constant.ErrorMsg.NOTIFICATION_NOT_FOUND;

@Service
public class PushNotificationService {

    @Autowired
    private FirebaseApp firebaseApp;
    @Autowired
    private DeviceRepository deviceRepository;
    @Autowired
    private NotificationRepository notificationRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Transactional
    public NotificationDto createNotification(NotificationRequest request){
        List<DeviceToken> devices = deviceRepository.findByUserId(request.getUserId());

        for (DeviceToken device : devices) {
            try {
                sendNotification(
                        device.getToken(),
                        request.getTitle(),
                        request.getBody()
                );
            } catch (FirebaseMessagingException e) {

                System.err.println("Failed to send notification: " + e.getMessage());
            }
        }
      return modelMapper.map( notificationRepository.save(NotificationEntity.builder()
                .title(request.getTitle())
                .body(request.getBody())
                .userId(request.getUserId())
                .build()),NotificationDto.class);
    }

    public void sendNotification(String token, String title, String body) throws FirebaseMessagingException {
        Message message = Message.builder()
                .setNotification(Notification.builder()
                        .setTitle(title)
                        .setBody(body)
                        .build())
                .setToken(token)
                .build();

        String response = FirebaseMessaging.getInstance(firebaseApp).send(message);

        System.out.println("Successfully sent message: " + response);
    }

    public List<NotificationDto> getNotificationsForUser(UUID userId) {
        return notificationRepository.findByUserId(userId)
                .stream()
                .map(entity->modelMapper.map(entity,NotificationDto.class))
                .toList();
    }

    public NotificationDto markAsRead(UUID notificationId) {
        NotificationEntity entity=notificationRepository.findById(notificationId)
                .orElseThrow(()->new RecordNotFoundException(NOTIFICATION_NOT_FOUND));
        entity.setRead(true);
        return modelMapper.map(notificationRepository.save(entity),NotificationDto.class);
    }
}