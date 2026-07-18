package src.ui;

import src.model.Complaint;
import src.model.User;

import src.repository.ComplaintRepository;

import src.service.ComplaintService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.List;

public class UserDashboard extends JFrame {

    private User user;

    private ComplaintService service;

    private JTable table;

    public UserDashboard(User user) {

        this.user = user;

        service = new ComplaintService(
                new ComplaintRepository());

        setTitle(
                "User Dashboard");

        setSize(700, 450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel();

        JLabel welcome = new JLabel(
                "Welcome : "
                        + user.getName());

        JButton addComplaint = new JButton(
                "New Complaint");

        JButton refresh = new JButton(
                "Refresh");

        top.add(welcome);

        top.add(addComplaint);

        top.add(refresh);

        add(top,
                BorderLayout.NORTH);

        table = new JTable();

        add(
                new JScrollPane(table),
                BorderLayout.CENTER);

        loadComplaints();

        addComplaint.addActionListener(e -> {

            new ComplaintForm(
                    user,
                    service)
                    .setVisible(true);

        });

        refresh.addActionListener(e -> {

            loadComplaints();

        });

    }

    private void loadComplaints() {

        String columns[] = {

                "ID",
                "Title",
                "Category",
                "Priority",
                "Status"

        };

        DefaultTableModel model = new DefaultTableModel(
                columns, 0);

        List<Complaint> complaints = service.getUserComplaints(
                user.getUserId());

        for (Complaint c : complaints) {

            model.addRow(
                    new Object[] {

                            c.getComplaintId(),

                            c.getTitle(),

                            c.getCategory(),

                            c.getPriority(),

                            c.getStatus()

                    });

        }

        table.setModel(model);

    }

}