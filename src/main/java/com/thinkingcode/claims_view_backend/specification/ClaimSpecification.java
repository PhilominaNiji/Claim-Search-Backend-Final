package com.thinkingcode.claims_view_backend.specification;

import com.thinkingcode.claims_view_backend.dto.ClaimSearchCriteria;
import com.thinkingcode.claims_view_backend.model.ClaimDashboardView;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;
//import java.util.Objects;

public class ClaimSpecification {

	public static Specification<ClaimDashboardView> withFilters(ClaimSearchCriteria criteria) {
		System.out.println("Status: " + criteria.getStatus());
	    System.out.println("Examiner: " + criteria.getExaminer());
	    System.out.println("ClaimantName: " + criteria.getClaimantFirstName());
		
		return Specification
                .where(claimantContains(criteria.getClaimantFirstName(), criteria.getClaimantLastName()))
                .and(claimNumberContains(criteria.getClaimNumber()))
                .and(incidentDateBetween(criteria.getFromIncidentDate(), criteria.getToIncidentDate()))
                .and(ssnContains(criteria.getSsn()))
                .and(statusEquals(criteria.getStatus()))
                .and(employeeNumberContains(criteria.getEmployeeNumber()))
                .and(examinerContains(criteria.getExaminer()))
                .and(employerContains(criteria.getEmployer()))
                .and(programContains(criteria.getProgram()))
                .and(claimantTypeContains(criteria.getClaimantType()))
                .and(org1Contains(criteria.getOrg1()))
                .and(org2Contains(criteria.getOrg2()))
                .and(jurisdictionClaimNumberContains(criteria.getJurisdictionClaimNumber()))
                .and(brokerNameContains(criteria.getBrokerName()))
                .and(emailContains(criteria.getEmail()))
                .and(phoneNumberContains(criteria.getCell_phone()))
                .and(dobEquals(criteria.getBirth_date()))
                .and(adjustingOfficerContains(criteria.getAdjustingOfficer()))
                .and(affiliationClaimNumberContains(criteria.getAffiliationClaimNumber()));
    }

    private static Specification<ClaimDashboardView> claimantContains(String firstName, String lastName) {
        return (root, query, cb) -> {
            if ((firstName == null || firstName.isEmpty()) &&
                (lastName == null || lastName.isEmpty())) return null;

            String fullName = ((firstName != null ? firstName : "") + " " +
                               (lastName != null ? lastName : "")).trim();

            return cb.like(cb.lower(root.get("claimant")), "%" + fullName.toLowerCase() + "%");
        };
    }


    private static Specification<ClaimDashboardView> claimNumberContains(String claimNumber) {
        return (root, query, cb) -> {
            if (claimNumber == null || claimNumber.isEmpty()) return null;
            return cb.like(cb.lower(root.get("claim")), "%" + claimNumber.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> incidentDateBetween(java.util.Date from, java.util.Date to) {
        return (root, query, cb) -> {
            if (from == null && to == null) return null;
            if (from != null && to != null)
                return cb.between(root.get("incidentDate"), from.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate(), to.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
            if (from != null)
                return cb.greaterThanOrEqualTo(root.get("incidentDate"), from.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
            return cb.lessThanOrEqualTo(root.get("incidentDate"), to.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        };
    }

    private static Specification<ClaimDashboardView> ssnContains(String ssn) {
        return (root, query, cb) -> {
            if (ssn == null || ssn.isEmpty()) return null;
            return cb.like(cb.lower(root.get("ssn")), "%" + ssn.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> statusEquals(String status) {
        return (root, query, cb) -> {
            if (status == null || status.isEmpty()) return null;
            return cb.equal(cb.lower(root.get("status")), status.toLowerCase());
        };
    }

    
    
    
    private static Specification<ClaimDashboardView> employeeNumberContains(String employeeNumber) {
        return (root, query, cb) -> {
            if (employeeNumber == null || employeeNumber.isEmpty()) return null;
            return cb.like(cb.lower(root.get("employee")), "%" + employeeNumber.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> examinerContains(String examiner) {
        return (root, query, cb) -> {
            if (examiner == null || examiner.isEmpty()) return null;
            return cb.like(cb.lower(root.get("examiner")), "%" + examiner.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> employerContains(String employer) {
        return (root, query, cb) -> {
            if (employer == null || employer.isEmpty()) return null;
            return cb.like(cb.lower(root.get("insured")), "%" + employer.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> programContains(String program) {
        return (root, query, cb) -> {
            if (program == null || program.isEmpty()) return null;
            return cb.like(cb.lower(root.get("claimType")), "%" + program.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> claimantTypeContains(String claimantType) {
        return (root, query, cb) -> {
            if (claimantType == null || claimantType.isEmpty()) return null;
            return cb.like(cb.lower(root.get("bodyPart")), "%" + claimantType.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> org1Contains(String org1) {
        return (root, query, cb) -> {
            if (org1 == null || org1.isEmpty()) return null;
            return cb.like(cb.lower(root.get("org1")), "%" + org1.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> org2Contains(String org2) {
        return (root, query, cb) -> {
            if (org2 == null || org2.isEmpty()) return null;
            return cb.like(cb.lower(root.get("org2")), "%" + org2.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> jurisdictionClaimNumberContains(String jcn) {
        return (root, query, cb) -> {
            if (jcn == null || jcn.isEmpty()) return null;
            return cb.like(cb.lower(root.get("jurisdictionClaimNumber")), "%" + jcn.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> brokerNameContains(String brokerName) {
        return (root, query, cb) -> {
            if (brokerName == null || brokerName.isEmpty()) return null;
            return cb.like(cb.lower(root.get("brokerName")), "%" + brokerName.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> emailContains(String email) {
        return (root, query, cb) -> {
            if (email == null || email.isEmpty()) return null;
            return cb.like(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%"); // adjust column if needed
        };
    }

    private static Specification<ClaimDashboardView> phoneNumberContains(String phoneNumber) {
        return (root, query, cb) -> {
            if (phoneNumber == null || phoneNumber.isEmpty()) return null;
            return cb.like(cb.lower(root.get("cell_phone")), "%" + phoneNumber.toLowerCase() + "%"); // adjust column if needed
        };
    }

    private static Specification<ClaimDashboardView> dobEquals(java.util.Date dob) {
        return (root, query, cb) -> {
            if (dob == null) return null;
            LocalDate localDob = dob.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            return cb.equal(root.get("birth_date"), localDob); // adjust if DOB field exists
        };
    }

    private static Specification<ClaimDashboardView> adjustingOfficerContains(String adjustingOfficer) {
        return (root, query, cb) -> {
            if (adjustingOfficer == null || adjustingOfficer.isEmpty()) return null;
            return cb.like(cb.lower(root.get("adjustingOffice")), "%" + adjustingOfficer.toLowerCase() + "%");
        };
    }

    private static Specification<ClaimDashboardView> affiliationClaimNumberContains(String affiliationClaimNumber) {
        return (root, query, cb) -> {
            if (affiliationClaimNumber == null || affiliationClaimNumber.isEmpty()) return null;
            return cb.like(cb.lower(root.get("claim")), "%" + affiliationClaimNumber.toLowerCase() + "%");
        };
    }
}