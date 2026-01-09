package com.mukesh.internSetuBe.projection;

import com.mukesh.internSetuBe.modules.identity.entity.Role;

import java.time.LocalDateTime;

public interface UserOnlyProjection {
    Long getId();
    String getEmail();
    String getPassword();
    Role getRole();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
    String getResetPassToken();
    LocalDateTime getResetPassTokenExpiry();
    LocalDateTime getUpdatedAt();
}
