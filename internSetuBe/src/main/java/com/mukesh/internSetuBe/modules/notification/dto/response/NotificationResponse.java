package com.mukesh.internSetuBe.modules.notification.dto.response;

import com.mukesh.internSetuBe.enums.NotificationType;

import java.time.LocalDateTime;

public record NotificationResponse(
        Long id,
        String title,
        String message,
        NotificationType type,
        Boolean isRead,
        String actionUrl,
        LocalDateTime createdAt
) {
}