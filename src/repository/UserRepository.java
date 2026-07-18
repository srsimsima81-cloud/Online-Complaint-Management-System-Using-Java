package src.repository;

import src.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private final String FILE_PATH = "data/users.txt";

    private List<User> users;

    public UserRepository() {

        users = new ArrayList<>();

        loadUsers();

    }

    // Save user into memory and file

    public void saveUser(User user) {

        users.add(user);

        writeUsers();

    }

    // Return all users

    public List<User> getAllUsers() {

        return users;

    }

    // Find user using email

    public User findByEmail(String email) {

        for (User user : users) {

            if (user.getEmail()
                    .equalsIgnoreCase(email)) {

                return user;

            }

        }

        return null;

    }

    // Store users permanently

    private void writeUsers() {

        try (
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter(FILE_PATH))) {

            for (User user : users) {

                writer.write(user.toString());

                writer.newLine();

            }

        } catch (IOException e) {

            System.out.println(
                    "Error saving users : "
                            + e.getMessage());

        }

    }

    // Load users when application starts

    private void loadUsers() {

        File file = new File(FILE_PATH);

        if (!file.exists())
            return;

        try (
                BufferedReader reader = new BufferedReader(
                        new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String data[] = line.split(",");

                User user = new User(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        Enum.valueOf(
                                src.model.Role.class,
                                data[4]));

                users.add(user);

            }

        } catch (Exception e) {

            System.out.println(
                    "Loading users failed");

        }

    }

}