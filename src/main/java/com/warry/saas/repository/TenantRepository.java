package com.warry.saas.repository;

import com.warry.saas.model.Plan;
import com.warry.saas.model.Tenant;
import com.warry.saas.model.TenantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, UUID> {

    Optional<Tenant> findBySlug(String slug);

    Optional<Tenant> findByEmail(String email);

    List<Tenant> findByStatus(TenantStatus status);

    List<Tenant> findByPlan(Plan plan);

    boolean existsBySlug(String slug);

    boolean existsByEmail(String email);
}
