package src.ui;

import src.model.User;
import src.repository.UserRepository;
import src.service.UserService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private UserService userService;

    public LoginFrame() {

        userService = new UserService(new UserRepository());

        setTitle("Online Complaint Management System");
        setSize(500, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("User Login", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(heading, gbc);

        gbc.gridwidth = 1;

        JLabel emailLabel = new JLabel("Email");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(emailLabel, gbc);

        emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(220, 30));

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(emailField, gbc);

        JLabel passwordLabel = new JLabel("Password");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(220, 30));

        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(passwordField, gbc);

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");

        login.setPreferredSize(new Dimension(100, 35));
        register.setPreferredSize(new Dimension(100, 35));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.add(login);
        buttonPanel.add(register);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(buttonPanel, gbc);

        add(panel);

        login.addActionListener(e -> {

            User user = userService.login(
                    emailField.getText().trim(),
                    new String(passwordField.getPassword()));

            if (user != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful");

                dispose();

                if (user.getRole().toString().equals("ADMIN")) {
                    new AdminDashboard().setVisible(true);
                } else {
                    new UserDashboard(user).setVisible(true);
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Email or Password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

        register.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
        });
    }
}