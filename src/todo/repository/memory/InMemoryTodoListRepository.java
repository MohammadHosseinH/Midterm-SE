package todo.repository.memory;

import todo.model.TodoList;
import todo.repository.TodoListRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryTodoListRepository implements TodoListRepository {

    private final Map<UUID, TodoList> todoLists = new HashMap<>();

    @Override
    public void save(TodoList todoList) {
        todoLists.put(todoList.getId(), todoList);
    }

    @Override
    public Optional<TodoList> findById(UUID id) {
        return Optional.ofNullable(todoLists.get(id));
    }

    @Override
    public List<TodoList> findAllByOwnerId(UUID ownerId) {
        List<TodoList> result = new ArrayList<>();

        for (TodoList todoList : todoLists.values()) {
            if (todoList.getOwnerId().equals(ownerId)) {
                result.add(todoList);
            }
        }

        return result;
    }

    @Override
    public boolean existsByOwnerIdAndName(UUID ownerId, String name) {
        return todoLists.values().stream()
                .anyMatch(todoList ->
                        todoList.getOwnerId().equals(ownerId)
                                && todoList.getName().equals(name));
    }

    @Override
    public void deleteById(UUID id) {
        todoLists.remove(id);
    }
}