package com.sprinsec.pulse_api.DTO;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CreateMonitorRequest (
    @NotBlank @Size(max = 100) String name,
    @Positive int interval_seconds,
    @PositiveOrZero int grace_seconds,
    @NotBlank @URL String webhook_url
) {}
