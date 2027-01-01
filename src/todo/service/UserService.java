package todo.service;

import todo.model.PasswordHash;
import todo.model.User;
import todo.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;
    private User currentUser;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean register(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        username = username.trim();

        if (username.isEmpty()) {
            return false;
        }

        if (password.length() < 8) {
            return false;
        }

        if (userRepository.existsByUsername(username)) {
            return false;
        }

        String hashedPassword = hashPassword(password);

        User user = new User(
                username,
                new PasswordHash(hashedPassword)
        );

        userRepository.save(user);

        return true;
    }

    public boolean login(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        username = username.trim();

        User user = userRepository.findByUsername(username)
                .orElse(null);

        if (user == null) {
            return false;
        }

        String hashedPassword = hashPassword(password);

        if (!user.getPasswordHash().getValue().equals(hashedPassword)) {
            return false;
        }

        currentUser = user;
        return true;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    private String hashPassword(String password) {

        try {
            java.security.MessageDigest digest =
                    java.security.MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    password.getBytes(java.nio.charset.StandardCharsets.UTF_8)
            );

            StringBuilder result = new StringBuilder();

            for (byte b : hash) {
                result.append(String.format("%02x", b));
            }

            return result.toString();

        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException("Hashing algorithm not available", e);
        }
    }
}