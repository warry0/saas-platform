package com.warry.saas.service;

import com.warry.saas.dto.TenantRequest;
import com.warry.saas.dto.TenantResponse;
import com.warry.saas.exception.TenantAlreadyExistsException;
import com.warry.saas.exception.TenantNotFoundException;
import com.warry.saas.model.Plan;
import com.warry.saas.model.Tenant;
import com.warry.saas.model.TenantStatus;
import com.warry.saas.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TenantService {

    private static final int TRIAL_DAYS = 14;

    private final TenantRepository tenantRepository;

    @Transactional
    public TenantResponse register(TenantRequest request) {
        if (tenantRepository.existsByEmail(request.email())) {
            throw new TenantAlreadyExistsException("Email already registered: " + request.email());
        }

        String slug = generateSlug(request.companyName());
        if (tenantRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Tenant tenant = Tenant.builder()
                .slug(slug)
                .companyName(request.companyName())
                .email(request.email())
                .plan(Plan.FREE)
                .trialEndsAt(Instant.now().plus(TRIAL_DAYS, ChronoUnit.DAYS))
                .build();

        tenant = tenantRepository.save(tenant);
        log.info("New tenant registered: slug={} plan={}", tenant.getSlug(), tenant.getPlan());
        return toResponse(tenant);
    }

    @Transactional
    public TenantResponse upgradePlan(UUID tenantId, Plan newPlan) {
        Tenant tenant = findOrThrow(tenantId);
        tenant.setPlan(newPlan);
        tenant.setStatus(TenantStatus.ACTIVE);
        tenant = tenantRepository.save(tenant);
        log.info("Tenant {} upgraded to plan={}", tenantId, newPlan);
        return toResponse(tenant);
    }

    @Transactional
    public TenantResponse suspend(UUID tenantId) {
        Tenant tenant = findOrThrow(tenantId);
        tenant.setStatus(TenantStatus.SUSPENDED);
        return toResponse(tenantRepository.save(tenant));
    }

    @Transactional(readOnly = true)
    public TenantResponse getBySlug(String slug) {
        return tenantRepository.findBySlug(slug)
                .map(this::toResponse)
                .orElseThrow(() -> new TenantNotFoundException("Tenant not found: " + slug));
    }

    private Tenant findOrThrow(UUID id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new TenantNotFoundException("Tenant not found: " + id));
    }

    private String generateSlug(String companyName) {
        return companyName.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-");
    }

    private TenantResponse toResponse(Tenant t) {
        return new TenantResponse(t.getId(), t.getSlug(), t.getCompanyName(),
                t.getEmail(), t.getPlan(), t.getStatus(), t.getCreatedAt(), t.getTrialEndsAt());
    }
}
