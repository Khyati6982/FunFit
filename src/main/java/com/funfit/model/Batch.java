package com.funfit.model;

public class Batch {
	private String batchId;
	private String batchName;
	private String startDate;
	private String endDate;
	
	public Batch(String batchId, String batchName, String startDate, String endDate) {
		this.batchId = batchId;
		this.batchName = batchName;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public String getBatchId() {
		return batchId;
	}

	public String getBatchName() {
		return batchName;
	}

	public String getStartDate() {
		return startDate;
	}

	public String getEndDate() {
		return endDate;
	}
}
