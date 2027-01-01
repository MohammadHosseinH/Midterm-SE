package todo.model;

import java.time.LocalDate;
import java.util.UUID;

public class Task {

    private final UUID id;
    private final UUID listId;
    private String title;
    private Priority priority;
    private LocalDate dueDate;
    private TaskStatus status;

    public Task(
            UUID listId,
            String title,
            Priority priority,
            LocalDate dueDate
    ) {
        this.id = UUID.randomUUID();
        this.listId = listId;
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = TaskStatus.PENDING;
    }

    public UUID getId() {
        return id;
    }

    public UUID getListId() {
        return listId;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void update(
            String title,
            Priority priority,
            LocalDate dueDate
    ) {
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public void changeStatus(TaskStatus status) {
        this.status = status;
    }
}