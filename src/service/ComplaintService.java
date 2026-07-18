package src.service;

import src.model.*;

import src.repository.ComplaintRepository;

import java.util.ArrayList;
import java.util.List;

public class ComplaintService {

    private ComplaintRepository repository;

    public ComplaintService(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Create complaint

    public Complaint createComplaint(

            String userId,
            String title,
            String description,
            Category category,
            Priority priority) {

        String id = generateComplaintId();

        Complaint complaint = new Complaint(

                id,
                userId,
                title,
                description,
                category,
                priority

        );

        repository
                .saveComplaint(complaint);

        return complaint;

    }

    // Complaint ID generator

    private String generateComplaintId() {

        return "CMP"
                +
                System.currentTimeMillis();

    }

    // Get complaints of a user

    public List<Complaint> getUserComplaints(
            String userId) {

        List<Complaint> result = new ArrayList<>();

        for (Complaint c : repository
                .getAllComplaints()) {

            if (c.getUserId()
                    .equals(userId)) {

                result.add(c);

            }

        }

        return result;

    }

    // Get complaint by id

    public Complaint getComplaintById(String id) {

        return repository
                .findById(id);

    }

    // Admin view all complaints

    public List<Complaint> getAllComplaints() {

        return repository
                .getAllComplaints();

    }

    // Assign admin

    public boolean assignComplaint(

            String complaintId,
            String admin) {

        Complaint complaint = repository
                .findById(complaintId);

        if (complaint == null)

            return false;

        complaint
                .setAssignedAdmin(admin);

        complaint
                .setStatus(
                        Status.ASSIGNED);

        repository
                .updateStorage();

        return true;

    }

    // Update complaint status

    public boolean updateStatus(

            String complaintId,
            Status status) {

        Complaint complaint = repository
                .findById(
                        complaintId);

        if (complaint == null)

            return false;

        complaint
                .setStatus(status);

        repository
                .updateStorage();

        return true;

    }

    // Add resolution

    public boolean addResolution(

            String complaintId,
            String resolution) {

        Complaint complaint = repository
                .findById(
                        complaintId);

        if (complaint == null)

            return false;

        complaint
                .setResolution(resolution);

        repository
                .updateStorage();

        return true;

    }

    // Search complaint

    public List<Complaint> search(String keyword) {

        List<Complaint> result = new ArrayList<>();

        for (Complaint c : repository
                .getAllComplaints()) {

            if (c.getComplaintId()
                    .contains(keyword)
                    ||
                    c.getTitle()
                            .toLowerCase()
                            .contains(
                                    keyword.toLowerCase())) {

                result.add(c);

            }

        }

        return result;

    }

}