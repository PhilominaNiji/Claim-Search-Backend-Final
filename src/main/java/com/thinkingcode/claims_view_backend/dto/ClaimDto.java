package com.thinkingcode.claims_view_backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClaimDto {
    private Long claimId;
    private String claim;
    private String adjOffice;
    private String claimant;
    private String ssn;
    private String status;
    private String incidentDate;
    private String type;
    private String brokerName;
    private String insured;
    private String examiner;
    private String supervisor;
    private String accepted;
    private String denied;
    private LocalDateTime closed;
    private String employee;
    private String jurisdiction;
    private String jurisdictionClaimNumber;
    private String bodyPart;
    private String org1;
    private String org2;
    private LocalDate addDate;
    private String insurer;

    // Default constructor
    public ClaimDto() {}

    // Full constructor
    public ClaimDto(Long claimId, String claim, String adjOffice, String claimant, String ssn,
                    String status, String incidentDate, String type, String brokerName, String insured,
                    String examiner, String supervisor, String accepted, String denied, LocalDateTime closed,
                    String employee, String jurisdiction, String jurisdictionClaimNumber, String bodyPart,
                    String org1, String org2, LocalDate addDate, String insurer) {
        this.claimId = claimId;
        this.claim = claim;
        this.adjOffice = adjOffice;
        this.claimant = claimant;
        this.ssn = ssn;
        this.status = status;
        this.incidentDate = incidentDate;
        this.type = type;
        this.brokerName = brokerName;
        this.insured = insured;
        this.examiner = examiner;
        this.supervisor = supervisor;
        this.accepted = accepted;
        this.denied = denied;
        this.closed = closed;
        this.employee = employee;
        this.jurisdiction = jurisdiction;
        this.jurisdictionClaimNumber = jurisdictionClaimNumber;
        this.bodyPart = bodyPart;
        this.org1 = org1;
        this.org2 = org2;
        this.addDate = addDate;
        this.insurer = insurer;
    }

    // Getters and Setters
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }

    public String getClaim() { return claim; }
    public void setClaim(String claim) { this.claim = claim; }

    public String getAdjOffice() { return adjOffice; }
    public void setAdjOffice(String adjOffice) { this.adjOffice = adjOffice; }

    public String getClaimant() { return claimant; }
    public void setClaimant(String claimant) { this.claimant = claimant; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getIncidentDate() { return incidentDate; }
    public void setIncidentDate(String incidentDate) { this.incidentDate = incidentDate; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getBrokerName() { return brokerName; }
    public void setBrokerName(String brokerName) { this.brokerName = brokerName; }

    public String getInsured() { return insured; }
    public void setInsured(String insured) { this.insured = insured; }

    public String getExaminer() { return examiner; }
    public void setExaminer(String examiner) { this.examiner = examiner; }

    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }

    public String getAccepted() { return accepted; }
    public void setAccepted(String accepted) { this.accepted = accepted; }

    public String getDenied() { return denied; }
    public void setDenied(String denied) { this.denied = denied; }

    public LocalDateTime getClosed() { return closed; }
    public void setClosed(LocalDateTime localDateTime) { this.closed = localDateTime; }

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

    public LocalDate getAddDate() { return addDate; }
    public void setAddDate(LocalDate localDate) { this.addDate = localDate; }

    public String getInsurer() { return insurer; }
    public void setInsurer(String insurer) { this.insurer = insurer; }

	public void setIncidentDate(LocalDate incidentDate2) {
		// TODO Auto-generated method stub
		
	}
}
