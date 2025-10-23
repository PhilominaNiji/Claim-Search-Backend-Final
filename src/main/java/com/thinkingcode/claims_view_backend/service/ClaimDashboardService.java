package com.thinkingcode.claims_view_backend.service;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import com.thinkingcode.claims_view_backend.dto.ClaimSearchCriteria;
import com.thinkingcode.claims_view_backend.model.ClaimDashboardView;
import com.thinkingcode.claims_view_backend.repository.ClaimDashboardRepository;
import com.thinkingcode.claims_view_backend.specification.ClaimSpecification;

@Service
public class ClaimDashboardService {

    private final ClaimDashboardRepository repository;

    public ClaimDashboardService(ClaimDashboardRepository repository) {
        this.repository = repository;
    }

    public List<ClaimDashboardView> getAllClaims() {
        return repository.findAll();
    }
    public List<ClaimDashboardView> searchClaims(ClaimSearchCriteria criteria) {
        // Fetch all claims (or you can use Specification for dynamic filters)
      //  List<ClaimDashboardView> allClaims = repository.findAll();

        Specification<ClaimDashboardView> spec = ClaimSpecification.withFilters(criteria);
        return repository.findAll(spec);
    }
       /* // Filter in memory (or better: use Specification/Criteria in repo)
        List<ClaimDto> filtered = allClaims.stream()
                .filter(c -> criteria.getClaimantFirstName() == null || c.getClaimant().equalsIgnoreCase(criteria.getClaimantFirstName()))
                .filter(c -> criteria.getClaimantLastName() == null || c.getClaimant().equalsIgnoreCase(criteria.getClaimantLastName()))

                .filter(c -> criteria.getClaimNumber() == null || c.getClaimId().toString().equals(criteria.getClaimNumber()))
                .filter(c -> criteria.getStatus() == null || c.getStatus().equalsIgnoreCase(criteria.getStatus()))
                // Add more filters for other fields as needed
                .map(c -> {
                    ClaimDto dto = new ClaimDto();
                    dto.setClaim(c.getClaim());
                    dto.setClaimId(c.getClaimId());
                    dto.setAdjOffice(c.getAdjustingOffice());
                    dto.setClaimant(c.getClaimant());
                    dto.setSsn(c.getSsn());
                    dto.setStatus(c.getStatus());
                    dto.setIncidentDate(c.getIncidentDate());
                    dto.setType(c.getClaimType());
                    dto.setBrokerName(c.getBrokerName());
                    dto.setInsured(c.getInsured());
                    dto.setExaminer(c.getExaminer());
                    dto.setSupervisor(c.getSupervisor());
                    dto.setAccepted(c.getAccepted());
                    dto.setDenied(c.getDenied());
                    dto.setClosed(c.getClosed());
                    dto.setEmployee(c.getEmployee());
                    dto.setJurisdiction(c.getJurisdiction());
                    dto.setJurisdictionClaimNumber(c.getJurisdictionClaimNumber());
                    dto.setBodyPart(c.getBodyPart());
                    dto.setOrg1(c.getOrg1());
                    dto.setOrg2(c.getOrg2());
                    dto.setAddDate(c.getAddDate());
                    dto.setInsurer(c.getInsurer());
                    return dto;
                })
                .collect(Collectors.toList());

        return filtered;
    */
    
}

