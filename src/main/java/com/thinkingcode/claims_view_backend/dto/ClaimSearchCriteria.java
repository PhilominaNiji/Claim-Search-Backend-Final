package com.thinkingcode.claims_view_backend.dto;

import java.util.Date;

public class ClaimSearchCriteria {
	private String claimantFirstName;
    private String claimantLastName;
	private String claimNumber;
    private Date fromIncidentDate;
    private Date toIncidentDate;
    private String ssn;
    private String status;
    private String employeeNumber;
    private String examiner;
    private String employer;
    private String program;
    private String claimantType;
    private String org1;
    private String org2;
    private String jurisdictionClaimNumber;
    private String brokerName;
    private String email;
    private String cell_phone;
    private Date birth_date;
    private String adjustingOfficer;
    private String affiliationClaimNumber;
	
    public String getClaimantFirstName() {
		return claimantFirstName;
	}
	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}
	public String getClaimantLastName() {
		return claimantLastName;
	}
	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}
	
	public String getClaimNumber() {
		return claimNumber;
	}
	public void setClaimNumber(String claimNumber) {
		this.claimNumber = claimNumber;
	}
	public Date getFromIncidentDate() {
		return fromIncidentDate;
	}
	public void setFromIncidentDate(Date fromIncidentDate) {
		this.fromIncidentDate = fromIncidentDate;
	}
	public Date getToIncidentDate() {
		return toIncidentDate;
	}
	public void setToIncidentDate(Date toIncidentDate) {
		this.toIncidentDate = toIncidentDate;
	}
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getEmployeeNumber() {
		return employeeNumber;
	}
	public void setEmployeeNumber(String employeeNumber) {
		this.employeeNumber = employeeNumber;
	}
	public String getExaminer() {
		return examiner;
	}
	public void setExaminer(String examiner) {
		this.examiner = examiner;
	}
	public String getEmployer() {
		return employer;
	}
	public void setEmployer(String employer) {
		this.employer = employer;
	}
	public String getProgram() {
		return program;
	}
	public void setProgram(String program) {
		this.program = program;
	}
	public String getClaimantType() {
		return claimantType;
	}
	public void setClaimantType(String claimantType) {
		this.claimantType = claimantType;
	}
	public String getOrg1() {
		return org1;
	}
	public void setOrg1(String org1) {
		this.org1 = org1;
	}
	public String getOrg2() {
		return org2;
	}
	public void setOrg2(String org2) {
		this.org2 = org2;
	}
	public String getJurisdictionClaimNumber() {
		return jurisdictionClaimNumber;
	}
	public void setJurisdictionClaimNumber(String jurisdictionClaimNumber) {
		this.jurisdictionClaimNumber = jurisdictionClaimNumber;
	}
	public String getBrokerName() {
		return brokerName;
	}
	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getAdjustingOfficer() {
		return adjustingOfficer;
	}
	public void setAdjustingOfficer(String adjustingOfficer) {
		this.adjustingOfficer = adjustingOfficer;
	}
	public String getAffiliationClaimNumber() {
		return affiliationClaimNumber;
	}
	public void setAffiliationClaimNumber(String affiliationClaimNumber) {
		this.affiliationClaimNumber = affiliationClaimNumber;
	}
	public String getCell_phone() {
		return cell_phone;
	}
	public void setCell_phone(String cell_phone) {
		this.cell_phone = cell_phone;
	}
	public Date getBirth_date() {
		return birth_date;
	}
	public void setBirth_date(Date birth_date) {
		this.birth_date = birth_date;
	}

    
}
