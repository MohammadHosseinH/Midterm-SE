package todo.repository.memory;

import todo.model.Task;
import todo.model.TodoList;
import todo.repository.TaskRepository;
import todo.repository.TodoListRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class InMemoryTaskRepository implements TaskRepository {

    private final Map<UUID, Task> tasks = new HashMap<>();
    private final TodoListRepository todoListRepository;

    public InMemoryTaskRepository(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    @Override
    public void save(Task task) {
        tasks.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findAllByListId(UUID listId) {
        List<Task> result = new ArrayList<>();

        for (Task task : tasks.values()) {
            if (task.getListId().equals(listId)) {
                result.add(task);
            }
        }

        return result;
    }

    @Override
    public List<Task> findAllByOwnerId(UUID ownerId) {
        List<TodoList> ownerLists =
                todoListRepository.findAllByOwnerId(ownerId);

        Set<UUID> ownerListIds = new HashSet<>();

        for (TodoList todoList : ownerLists) {
            ownerListIds.add(todoList.getId());
        }

        List<Task> result = new ArrayList<>();

        for (Task task : tasks.values()) {
            if (ownerListIds.contains(task.getListId())) {
                result.add(task);
            }
        }

        return result;
    }

    @Override
    public int countByListId(UUID listId) {
        int count = 0;

        for (Task task : tasks.values()) {
            if (task.getListId().equals(listId)) {
                count++;
            }
        }

        return count;
    }

    @Override
    public void deleteById(UUID id) {
        tasks.remove(id);
    }
}