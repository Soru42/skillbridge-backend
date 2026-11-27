package com.skillbridge.skillbridge_backend.model;

import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "resumes")
public class Resume {

	@Id
	private String id;

	// Har user ka sirf ek resume (server token se set karega)
	private String userEmail;

	// Resume ka poora data (personal, education, projects...) jaisa React bhejta hai
	private Map<String, Object> data;

	public Resume() {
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

	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}
}