package com.thinkingcode.claims_view_backend.repository;

import com.thinkingcode.claims_view_backend.model.ClaimDashboardView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ClaimDashboardRepository extends JpaRepository<ClaimDashboardView, Long>,JpaSpecificationExecutor<ClaimDashboardView> {
}
