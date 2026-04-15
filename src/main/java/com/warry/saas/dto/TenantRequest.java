package com.warry.saas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record TenantRequest(
        @NotBlank String companyName,
        @NotBlank @Email String email
) {}
