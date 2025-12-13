package com.mukesh.internSetuBe.projection;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

public interface CollegeOnlyProjection {
    Long  getId();

    String getName();

    String getAddress();

    String getWebsite();

    String getEmailDomain();

    LocalDateTime getCreatedAt();

    LocalDateTime getUpdatedAt();

}
