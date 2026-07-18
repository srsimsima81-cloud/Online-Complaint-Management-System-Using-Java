package src.repository;

import src.model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintRepository {

    private final String FILE_PATH = "data/complaints.txt";

    private List<Complaint> complaints;

    public ComplaintRepository() {

        complaints = new ArrayList<>();

        loadComplaints();

    }

    public void saveComplaint(
            Complaint complaint) {

        complaints.add(complaint);

        writeComplaints();

    }

    public List<Complaint> getAllComplaints() {

        return complaints;

    }

    public Complaint findById(
            String id) {

        for (Complaint complaint : complaints) {

            if (complaint
                    .getComplaintId()
                    .equals(id)) {

                return complaint;

            }

        }

        return null;

    }

    public void updateStorage() {

        writeComplaints();

    }

    private void writeComplaints() {

        try (
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter(FILE_PATH))) {

            for (Complaint c : complaints) {

                writer.write(
                        c.toString());

                writer.newLine();

            }

        } catch (IOException e) {

            System.out.println(
                    "Complaint save error");

        }

    }

    private void loadComplaints() {

        File file = new File(FILE_PATH);

        if (!file.exists())
            return;

        try (
                BufferedReader reader = new BufferedReader(
                        new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String data[] = line.split(",");

                Complaint complaint = new Complaint(

                        data[0],
                        data[1],
                        data[2],
                        data[3],

                        Category.valueOf(
                                data[4]),

                        Priority.valueOf(
                                data[5])

                );

                complaint.setStatus(
                        Status.valueOf(data[6]));

                complaint.setAssignedAdmin(
                        data[7]);

                complaint.setResolution(
                        data[8]);

                complaints.add(
                        complaint);

            }

        } catch (Exception e) {

            System.out.println(
                    "Complaint loading failed");

        }

    }

}