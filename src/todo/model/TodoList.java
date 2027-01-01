package todo.model;

import java.util.UUID;

public class TodoList {

    private final UUID id;
    private final UUID ownerId;
    private String name;

    public TodoList(UUID ownerId, String name) {
        this.id = UUID.randomUUID();
        this.ownerId = ownerId;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}