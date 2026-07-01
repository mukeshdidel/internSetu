package com.mukesh.internSetuBe.modules.employer.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmployerApplicationSendEmailRequest(
        @NotBlank(message = "recipientEmail is required")
        @Email(message = "recipientEmail must be a valid email")
        String recipientEmail,

        @NotBlank(message = "subject is required")
        String subject,

        @NotBlank(message = "message is required")
        String message
) {
}

