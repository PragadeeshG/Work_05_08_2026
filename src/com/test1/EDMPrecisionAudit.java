package com.test1;

public class EDMPrecisionAudit {
	private long precisionAuditId;
	private long precisionId;
	private String auditType;
	private long previousPrecisionGB;
	private long updatedPrecisionGB;
	private String changeReason;
	private String changedBy;
	private String changedDate;
	private String businessJustification;
	private String auditReeferenceNumber;
	private String complianceStatus;

	public EDMPrecisionAudit() {

	}

	public EDMPrecisionAudit(long precisionAuditId, long precisionId, String auditType, long previousPrecisionGB,
			long updatedPrecisionGB, String changeReason, String changedBy, String changedDate,
			String businessJustification, String auditReeferenceNumber, String complianceStatus) {
		super();
		this.precisionAuditId = precisionAuditId;
		this.precisionId = precisionId;
		this.auditType = auditType;
		this.previousPrecisionGB = previousPrecisionGB;
		this.updatedPrecisionGB = updatedPrecisionGB;
		this.changeReason = changeReason;
		this.changedBy = changedBy;
		this.changedDate = changedDate;
		this.businessJustification = businessJustification;
		this.auditReeferenceNumber = auditReeferenceNumber;
		this.complianceStatus = complianceStatus;
	}

	public long getPrecisionAuditId() {
		return precisionAuditId;
	}

	public void setPrecisionAuditId(long precisionAuditId) {
		this.precisionAuditId = precisionAuditId;
	}

	public long getPrecisionId() {
		return precisionId;
	}

	public void setPrecisionId(long precisionId) {
		this.precisionId = precisionId;
	}

	public String getAuditType() {
		return auditType;
	}

	public void setAuditType(String auditType) {
		this.auditType = auditType;
	}

	public long getPreviousPrecisionGB() {
		return previousPrecisionGB;
	}

	public void setPreviousPrecisionGB(long previousPrecisionGB) {
		this.previousPrecisionGB = previousPrecisionGB;
	}

	public long getUpdatedPrecisionGB() {
		return updatedPrecisionGB;
	}

	public void setUpdatedPrecisionGB(long updatedPrecisionGB) {
		this.updatedPrecisionGB = updatedPrecisionGB;
	}

	public String getChangeReason() {
		return changeReason;
	}

	public void setChangeReason(String changeReason) {
		this.changeReason = changeReason;
	}

	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	public String getChangedDate() {
		return changedDate;
	}

	public void setChangedDate(String changedDate) {
		this.changedDate = changedDate;
	}

	public String getBusinessJustification() {
		return businessJustification;
	}

	public void setBusinessJustification(String businessJustification) {
		this.businessJustification = businessJustification;
	}

	public String getAuditReeferenceNumber() {
		return auditReeferenceNumber;
	}

	public void setAuditReeferenceNumber(String auditReeferenceNumber) {
		this.auditReeferenceNumber = auditReeferenceNumber;
	}

	public String getComplianceStatus() {
		return complianceStatus;
	}

	public void setComplianceStatus(String complianceStatus) {
		this.complianceStatus = complianceStatus;
	}

}
