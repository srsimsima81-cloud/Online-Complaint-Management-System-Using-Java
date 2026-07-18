package src.service;

import src.model.Role;
import src.model.User;
import src.repository.UserRepository;

import java.util.UUID;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;

    }

    // Register new user

    public boolean register(
            String name,
            String email,
            String password,
            Role role) {

        if (name.isEmpty()
                || email.isEmpty()
                || password.isEmpty()) {

            return false;

        }

        // Check duplicate email

        if (userRepository
                .findByEmail(email) != null) {

            return false;

        }

        String userId = "U" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 5)
                        .toUpperCase();

        User user = new User(
                userId,
                name,
                email,
                password,
                role);

        userRepository.saveUser(user);

        return true;

    }

    // Login validation

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email);

        System.out.println("Entered Email    : [" + email + "]");
        System.out.println("Entered Password : [" + password + "]");

        if (user != null) {
            System.out.println("Stored Email     : [" + user.getEmail() + "]");
            System.out.println("Stored Password  : [" + user.getPassword() + "]");
        } else {
            System.out.println("User not found.");
        }

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    public User getUser(
            String email) {

        return userRepository
                .findByEmail(email);

    }

}