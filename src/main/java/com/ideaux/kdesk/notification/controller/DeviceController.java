package com.ideaux.kdesk.notification.controller;

import com.ideaux.kdesk.notification.entity.DeviceToken;
import com.ideaux.kdesk.notification.model.DeviceTokenDto;
import com.ideaux.kdesk.notification.repository.DeviceRepository;
import com.ideaux.kdesk.notification.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping("/register")
    public ResponseEntity<String> registerDevice(@RequestBody DeviceTokenDto request) {
        DeviceToken deviceToken = new DeviceToken();
        deviceToken.setToken(request.getFcmToken());
        deviceToken.setUserId(request.getUserId());

        deviceService.saveDeviceToken(deviceToken);

        return ResponseEntity.ok("Device registered successfully");
    }
}
