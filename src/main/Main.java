package src.main;

import src.model.Role;

import src.repository.UserRepository;

import src.service.UserService;

import src.ui.LoginFrame;

import src.utility.FileManager;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Create data folder

        FileManager.createDataFolder();

        // Create default admin account

        UserRepository repository = new UserRepository();

        UserService service = new UserService(repository);

        if (repository
                .findByEmail(
                        "admin@gmail.com") == null) {

            service.register(

                    "System Admin",

                    "admin@gmail.com",

                    "admin123",

                    Role.ADMIN

            );

        }

        // Start GUI

        SwingUtilities.invokeLater(
                () -> {

                    LoginFrame frame = new LoginFrame();

                    frame.setVisible(true);

                });

    }

}