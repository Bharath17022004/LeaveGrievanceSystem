package com.LeaveGrievanceSystem.Model;

public class Grievance {

    private int grievanceId;
    private int userId;

    private String subject;
    private String description;

    private String status;

    public Grievance() {
    }

    public Grievance(int grievanceId, int userId,
                     String subject,
                     String description,
                     String status) {

        this.grievanceId = grievanceId;
        this.userId = userId;
        this.subject = subject;
        this.description = description;
        this.status = status;
    }

    public int getGrievanceId() {
        return grievanceId;
    }

    public void setGrievanceId(int grievanceId) {
        this.grievanceId = grievanceId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}	