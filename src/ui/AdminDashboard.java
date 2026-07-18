package src.ui;

import src.model.Complaint;
import src.model.Status;

import src.repository.ComplaintRepository;

import src.service.ComplaintService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {

    private ComplaintService service;

    private JTable table;

    private JTextField searchField;

    public AdminDashboard() {

        service = new ComplaintService(
                new ComplaintRepository());

        setTitle(
                "Admin Dashboard");

        setSize(
                900,
                500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel();

        searchField = new JTextField(15);

        JButton search = new JButton(
                "Search");

        JButton refresh = new JButton(
                "Refresh");

        JButton assign = new JButton(
                "Assign");

        JButton update = new JButton(
                "Update Status");

        JButton resolve = new JButton(
                "Add Resolution");

        top.add(
                new JLabel("Search"));

        top.add(searchField);

        top.add(search);

        top.add(refresh);

        top.add(assign);

        top.add(update);

        top.add(resolve);

        add(
                top,
                BorderLayout.NORTH);

        table = new JTable();

        add(
                new JScrollPane(table),
                BorderLayout.CENTER);

        loadComplaints();

        refresh.addActionListener(e -> {

            loadComplaints();

        });

        search.addActionListener(e -> {

            loadSearchResults(
                    searchField.getText());

        });

        assign.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1)
                return;

            String id = table.getValueAt(
                    row, 0)
                    .toString();

            String admin = JOptionPane.showInputDialog(
                    this,
                    "Enter admin name");

            service.assignComplaint(
                    id,
                    admin);

            loadComplaints();

        });

        update.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1)
                return;

            String id = table.getValueAt(
                    row, 0)
                    .toString();

            Status status = (Status) JOptionPane.showInputDialog(

                    this,

                    "Select Status",

                    "Status",

                    JOptionPane.PLAIN_MESSAGE,

                    null,

                    new Status[] {

                            Status.IN_PROGRESS,

                            Status.RESOLVED,

                            Status.CLOSED

                    },

                    Status.IN_PROGRESS

            );

            if (status != null) {

                service.updateStatus(
                        id,
                        status);

            }

            loadComplaints();

        });

        resolve.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1)
                return;

            String id = table.getValueAt(
                    row, 0)
                    .toString();

            String note = JOptionPane.showInputDialog(
                    this,
                    "Resolution details");

            service.addResolution(
                    id,
                    note);

            loadComplaints();

        });

    }

    private void loadComplaints() {

        display(
                service.getAllComplaints());

    }

    private void loadSearchResults(
            String keyword) {

        display(
                service.search(keyword));

    }

    private void display(
            List<Complaint> complaints) {

        String columns[] = {

                "ID",

                "User",

                "Title",

                "Category",

                "Priority",

                "Status",

                "Admin"

        };

        DefaultTableModel model = new DefaultTableModel(
                columns,
                0);

        for (Complaint c : complaints) {

            model.addRow(
                    new Object[] {

                            c.getComplaintId(),

                            c.getUserId(),

                            c.getTitle(),

                            c.getCategory(),

                            c.getPriority(),

                            c.getStatus(),

                            c.getAssignedAdmin()

                    });

        }

        table.setModel(model);

    }

}