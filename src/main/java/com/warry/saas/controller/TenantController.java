package com.warry.saas.controller;

import com.warry.saas.dto.TenantRequest;
import com.warry.saas.dto.TenantResponse;
import com.warry.saas.model.Plan;
import com.warry.saas.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @PostMapping("/register")
    public ResponseEntity<TenantResponse> register(@Valid @RequestBody TenantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tenantService.register(request));
    }

    @GetMapping("/{slug}")
    public ResponseEntity<TenantResponse> getBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(tenantService.getBySlug(slug));
    }

    @PatchMapping("/{id}/plan")
    public ResponseEntity<TenantResponse> upgradePlan(
            @PathVariable UUID id, @RequestParam Plan plan) {
        return ResponseEntity.ok(tenantService.upgradePlan(id, plan));
    }

    @PatchMapping("/{id}/suspend")
    public ResponseEntity<TenantResponse> suspend(@PathVariable UUID id) {
        return ResponseEntity.ok(tenantService.suspend(id));
    }
}
