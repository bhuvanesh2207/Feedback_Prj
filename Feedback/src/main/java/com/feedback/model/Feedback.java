package com.feedback.model;


import java.sql.Timestamp;

public class Feedback {
    private int id;
    private String name;
    private String email;
    private String department;
    private String category;
    private String feedbackText;
    private String status;
    private Timestamp createdAt;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getFeedbackText() {
        return feedbackText;
    }
    public void setFeedbackText(String feedbackText) {
        this.feedbackText = feedbackText;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Feedback() {}

    public Feedback(String name, String email, String department, String category, String feedbackText) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.category = category;
        this.feedbackText = feedbackText;
        this.status = "Pending";
    }
	@Override
	public String toString() {
		return "Feedback [id=" + id + ", name=" + name + ", email=" + email + ", department=" + department
				+ ", category=" + category + ", feedbackText=" + feedbackText + ", status=" + status + ", createdAt="
				+ createdAt + "]";
	}
    
    
}
