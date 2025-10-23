package com.thinkingcode.claims_view_backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.thinkingcode.claims_view_backend.dto.ClaimDto;
import com.thinkingcode.claims_view_backend.dto.ClaimSearchCriteria;
import com.thinkingcode.claims_view_backend.model.ClaimDashboardView;
import com.thinkingcode.claims_view_backend.service.ClaimDashboardService;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "http://localhost:4200")
public class ClaimDashboardController {

    private final ClaimDashboardService service;

    public ClaimDashboardController(ClaimDashboardService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClaimDashboardView> getAllClaims() {
        return service.getAllClaims();
    }
    
    @PostMapping("/search")
    public List<ClaimDashboardView> searchClaims(@RequestBody  ClaimSearchCriteria criteria) {
        return service.searchClaims(criteria);
    }
}
