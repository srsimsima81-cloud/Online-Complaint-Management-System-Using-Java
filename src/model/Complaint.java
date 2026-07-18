package src.model;

import java.time.LocalDateTime;

public class Complaint {

    private String complaintId;

    private String userId;

    private String title;

    private String description;

    private Category category;

    private Priority priority;

    private Status status;

    private String assignedAdmin;

    private String resolution;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    public Complaint(
            String complaintId,
            String userId,
            String title,
            String description,
            Category category,
            Priority priority) {

        this.complaintId = complaintId;
        this.userId = userId;
        this.title = title;
        this.description = description;

        this.category = category;
        this.priority = priority;

        this.status = Status.OPEN;

        this.createdDate = LocalDateTime.now();

        this.updatedDate = LocalDateTime.now();

    }

    public String getComplaintId() {
        return complaintId;
    }

    public String getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {

        this.status = status;
        this.updatedDate = LocalDateTime.now();

    }

    public void setAssignedAdmin(String admin) {

        this.assignedAdmin = admin;

    }

    public void setResolution(String resolution) {

        this.resolution = resolution;

    }

    public String getAssignedAdmin() {

        return assignedAdmin;

    }

    public String getResolution() {

        return resolution;

    }

    @Override
    public String toString() {

        return complaintId +
                "," + userId +
                "," + title +
                "," + description +
                "," + category +
                "," + priority +
                "," + status +
                "," + assignedAdmin +
                "," + resolution +
                "," + createdDate +
                "," + updatedDate;

    }

}