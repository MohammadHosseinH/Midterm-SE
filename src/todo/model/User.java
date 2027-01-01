package todo.model;

import java.util.UUID;

public class User {

    private final UUID id;
    private final String username;
    private final PasswordHash passwordHash;

    public User(String username, PasswordHash passwordHash) {
        this.id = UUID.randomUUID();
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public PasswordHash getPasswordHash() {
        return passwordHash;
    }
}