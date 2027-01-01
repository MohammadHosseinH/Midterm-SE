package todo.repository;

import todo.model.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {

    void save(Task task);

    Optional<Task> findById(UUID id);

    List<Task> findAllByListId(UUID listId);

    List<Task> findAllByOwnerId(UUID ownerId);

    int countByListId(UUID listId);

    void deleteById(UUID id);
}