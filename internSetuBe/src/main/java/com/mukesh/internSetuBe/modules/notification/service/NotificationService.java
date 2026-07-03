package com.mukesh.internSetuBe.modules.notification.service;

import com.mukesh.internSetuBe.enums.NotificationType;
import com.mukesh.internSetuBe.models.Notification;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.notification.dto.response.NotificationResponse;
import com.mukesh.internSetuBe.modules.notification.repo.NotificationRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepo notificationRepo;
    private final UserService userService;

    public Notification createNotification(User user, String title, String message, NotificationType type, String actionUrl) {
        Notification notification = Notification.builder()
                .user(user)
                .title(title)
                .message(message)
                .type(type)
                .actionUrl(actionUrl)
                .isRead(false)
                .build();

        return notificationRepo.save(notification);
    }

    public List<NotificationResponse> getMyNotifications() {
        Long userId = userService.getCurrentUserId();
        return notificationRepo.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public long getUnreadCount() {
        Long userId = userService.getCurrentUserId();
        return notificationRepo.countByUserIdAndIsReadFalse(userId);
    }

    @Transactional
    public void markAsRead(Long notificationId) {
        Long userId = userService.getCurrentUserId();
        int updated = notificationRepo.markAsRead(notificationId, userId);
        if (updated == 0) {
            throw new EntityNotFoundException("notification not found");
        }
    }

    private NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.getIsRead(),
                notification.getActionUrl(),
                notification.getCreatedAt()
        );
    }
}