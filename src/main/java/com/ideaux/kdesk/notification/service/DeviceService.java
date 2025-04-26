package com.ideaux.kdesk.notification.service;

import com.ideaux.kdesk.notification.entity.DeviceToken;
import com.ideaux.kdesk.notification.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeviceService {
    private final DeviceRepository deviceRepository ;

    public void saveDeviceToken(DeviceToken deviceToken){
        deviceRepository.save(deviceToken);
    }


}
