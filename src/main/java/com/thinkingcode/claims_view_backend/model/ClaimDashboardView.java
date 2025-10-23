package com.thinkingcode.claims_view_backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "claim_dashboard_view")
public class ClaimDashboardView {

    @Id
    @Column(name = "claim_id")
    private Long claimId;

    @Column(name = "incident_date")
    private LocalDate incidentDate;

    @Column(name = "closed")
    private LocalDateTime closed;

    @Column(name = "add_date")
    private LocalDate addDate;

    @Column(name = "status")
    private String status;

    @Column(name = "claim_type")
    private String claimType;

    @Column(name = "broker_name")
    private String brokerName;

    @Column(name = "insured")
    private String insured;

    @Column(name = "insurer")
    private String insurer;

    @Column(name = "claim")
    private String claim;

    @Column(name = "supervisor")
    private String supervisor;

    @Column(name = "accepted")
    private String accepted;

    @Column(name = "denied")
    private String denied;

    @Column(name = "employee")
    private String employee;

    @Column(name = "jurisdiction")
    private String jurisdiction;

    @Column(name = "jurisdiction_claim_number")
    private String jurisdictionClaimNumber;

    @Column(name = "body_part")
    private String bodyPart;

    @Column(name = "org1")
    private String org1;

    @Column(name = "org2")
    private String org2;

    @Column(name = "examiner")
    private String examiner;

    @Column(name = "adjusting_office")
    private String adjustingOffice;

    @Column(name = "claimant")
    private String claimant;

    @Column(name = "ssn")
    private String ssn;

    // ✅ Getters and Setters
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }

    public LocalDate getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }

    public LocalDateTime getClosed() { return closed; }
    public void setClosed(LocalDateTime closed) { this.closed = closed; }

    public LocalDate getAddDate() { return addDate; }
    public void setAddDate(LocalDate addDate) { this.addDate = addDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getClaimType() { return claimType; }
    public void setClaimType(String claimType) { this.claimType = claimType; }

    public String getBrokerName() { return brokerName; }
    public void setBrokerName(String brokerName) { this.brokerName = brokerName; }

    public String getInsured() { return insured; }
    public void setInsured(String insured) { this.insured = insured; }

    public String getInsurer() { return insurer; }
    public void setInsurer(String insurer) { this.insurer = insurer; }

    public String getClaim() { return claim; }
    public void setClaim(String claim) { this.claim = claim; }

    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }

    public String getAccepted() { return accepted; }
    public void setAccepted(String accepted) { this.accepted = accepted; }

    public String getDenied() { return denied; }
    public void setDenied(String denied) { this.denied = denied; }

    public String getEmployee() { return employee; }
    public void setEmployee(String employee) { this.employee = employee; }

    public String getJurisdiction() { return jurisdiction; }
    public void setJurisdiction(String jurisdiction) { this.jurisdiction = jurisdiction; }

    public String getJurisdictionClaimNumber() { return jurisdictionClaimNumber; }
    public void setJurisdictionClaimNumber(String jurisdictionClaimNumber) { this.jurisdictionClaimNumber = jurisdictionClaimNumber; }

    public String getBodyPart() { return bodyPart; }
    public void setBodyPart(String bodyPart) { this.bodyPart = bodyPart; }

    public String getOrg1() { return org1; }
    public void setOrg1(String org1) { this.org1 = org1; }

    public String getOrg2() { return org2; }
    public void setOrg2(String org2) { this.org2 = org2; }

    public String getExaminer() { return examiner; }
    public void setExaminer(String examiner) { this.examiner = examiner; }

    public String getAdjustingOffice() { return adjustingOffice; }
    public void setAdjustingOffice(String adjustingOffice) { this.adjustingOffice = adjustingOffice; }

    public String getClaimant() { return claimant; }
    public void setClaimant(String claimant) { this.claimant = claimant; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }
}
