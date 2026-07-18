package src.ui;

import src.model.*;

import src.service.ComplaintService;

import javax.swing.*;

import java.awt.*;

public class ComplaintForm extends JFrame {

    JTextField titleField;

    JTextArea descriptionArea;

    JComboBox<Category> category;

    JComboBox<Priority> priority;

    User user;

    ComplaintService service;

    public ComplaintForm(
            User user,
            ComplaintService service) {

        this.user = user;

        this.service = service;

        setTitle(
                "Register Complaint");

        setSize(450, 450);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel(
                new GridLayout(6, 1, 10, 10));

        panel.setBorder(
                BorderFactory
                        .createEmptyBorder(
                                20, 20, 20, 20));

        titleField = new JTextField();

        descriptionArea = new JTextArea();

        category = new JComboBox<>(
                Category.values());

        priority = new JComboBox<>(
                Priority.values());

        JButton submit = new JButton(
                "Submit Complaint");

        panel.add(
                new JLabel("Title"));

        panel.add(titleField);

        panel.add(
                new JLabel("Description"));

        panel.add(
                new JScrollPane(
                        descriptionArea));

        panel.add(category);

        panel.add(priority);

        panel.add(submit);

        add(panel);

        submit.addActionListener(e -> {

            if (titleField
                    .getText()
                    .isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Title required");

                return;

            }

            Complaint complaint = service.createComplaint(

                    user.getUserId(),

                    titleField.getText(),

                    descriptionArea.getText(),

                    (Category) category.getSelectedItem(),

                    (Priority) priority.getSelectedItem()

            );

            JOptionPane.showMessageDialog(
                    this,

                    "Complaint Registered\nID : "
                            + complaint.getComplaintId()

            );

            dispose();

        });

    }

}