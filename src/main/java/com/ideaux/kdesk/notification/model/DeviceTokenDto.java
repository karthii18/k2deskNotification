package com.ideaux.kdesk.notification.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceTokenDto {

    private String fcmToken;
    private UUID userId;
    private String deviceDetail;
}
