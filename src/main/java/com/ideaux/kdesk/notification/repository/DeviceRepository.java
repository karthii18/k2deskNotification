package com.ideaux.kdesk.notification.repository;

import com.ideaux.kdesk.notification.entity.DeviceToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DeviceRepository extends JpaRepository<DeviceToken, Long> {
    List<DeviceToken> findByUserId(UUID userId);
}