package src.ui;

import src.model.Role;
import src.repository.UserRepository;
import src.service.UserService;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;

    private UserService service;

    public RegisterFrame() {

        service = new UserService(new UserRepository());

        setTitle("Create Account");
        setSize(500, 330);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("User Registration", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(heading, gbc);

        gbc.gridwidth = 1;

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Full Name"), gbc);

        nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(220, 30));

        gbc.gridx = 1;
        panel.add(nameField, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Email"), gbc);

        emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(220, 30));

        gbc.gridx = 1;
        panel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Password"), gbc);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(220, 30));

        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        JButton registerButton = new JButton("Create Account");
        registerButton.setPreferredSize(new Dimension(150, 35));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(registerButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(buttonPanel, gbc);

        add(panel);

        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields.",
                        "Validation",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            boolean result = service.register(
                    name,
                    email,
                    password,
                    Role.USER);

            if (result) {

                JOptionPane.showMessageDialog(
                        this,
                        "Account Created Successfully!");

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Email already exists.",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

    }

}