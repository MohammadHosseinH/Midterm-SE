package todo.repository;

import todo.model.TodoList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TodoListRepository {

    void save(TodoList todoList);

    Optional<TodoList> findById(UUID id);

    List<TodoList> findAllByOwnerId(UUID ownerId);

    boolean existsByOwnerIdAndName(UUID ownerId, String name);

    void deleteById(UUID id);
}