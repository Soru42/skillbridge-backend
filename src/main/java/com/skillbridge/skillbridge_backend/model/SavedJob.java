package com.skillbridge.skillbridge_backend.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;

@Document(collection = "saved_jobs")
public class SavedJob {

	@Id
	private String id;

	private String userEmail;

	@NotBlank(message = "Job title is required")
	private String jobTitle;

	private String company;
	private int matchPercent;
	private List<String> matchedSkills;
	private List<String> missingSkills;
	private String dateAnalyzed;

	// Naye fields (frontend inhe bhejta hai)
	private String jobDescription;
	private List<String> softMatched;
	private List<String> softMissing;

	public SavedJob() {
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public int getMatchPercent() {
		return matchPercent;
	}

	public void setMatchPercent(int matchPercent) {
		this.matchPercent = matchPercent;
	}

	public List<String> getMatchedSkills() {
		return matchedSkills;
	}

	public void setMatchedSkills(List<String> matchedSkills) {
		this.matchedSkills = matchedSkills;
	}

	public List<String> getMissingSkills() {
		return missingSkills;
	}

	public void setMissingSkills(List<String> missingSkills) {
		this.missingSkills = missingSkills;
	}

	public String getDateAnalyzed() {
		return dateAnalyzed;
	}

	public void setDateAnalyzed(String dateAnalyzed) {
		this.dateAnalyzed = dateAnalyzed;
	}

	public String getJobDescription() {
		return jobDescription;
	}

	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}

	public List<String> getSoftMatched() {
		return softMatched;
	}

	public void setSoftMatched(List<String> softMatched) {
		this.softMatched = softMatched;
	}

	public List<String> getSoftMissing() {
		return softMissing;
	}

	public void setSoftMissing(List<String> softMissing) {
		this.softMissing = softMissing;
	}
}