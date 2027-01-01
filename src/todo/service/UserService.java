package todo.service;

import todo.model.PasswordHash;
import todo.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    private final Map<String, User> users = new HashMap<>();
    private User currentUser;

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

        if (users.containsKey(username)) {
            return false;
        }

        String hashedPassword = hashPassword(password);

        User user = new User(
                username,
                new PasswordHash(hashedPassword)
        );

        users.put(username, user);

        return true;
    }

    public boolean login(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        username = username.trim();

        User user = users.get(username);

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