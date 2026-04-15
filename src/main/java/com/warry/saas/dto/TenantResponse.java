package com.warry.saas.dto;

import com.warry.saas.model.Plan;
import com.warry.saas.model.TenantStatus;

import java.time.Instant;
import java.util.UUID;

public record TenantResponse(
        UUID id,
        String slug,
        String companyName,
        String email,
        Plan plan,
        TenantStatus status,
        Instant createdAt,
        Instant trialEndsAt
) {}
