package todo.service;

import todo.model.TodoList;
import todo.model.User;
import todo.repository.TaskRepository;
import todo.repository.TodoListRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TodoListService {

    private final UserService userService;
    private final TodoListRepository todoListRepository;
    private final TaskRepository taskRepository;

    public TodoListService(
            UserService userService,
            TodoListRepository todoListRepository,
            TaskRepository taskRepository
    ) {
        this.userService = userService;
        this.todoListRepository = todoListRepository;
        this.taskRepository = taskRepository;
    }

    public boolean createList(String name) {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null || name == null) {
            return false;
        }

        name = name.trim();

        if (name.isEmpty() || name.length() > 40) {
            return false;
        }

        if (todoListRepository.existsByOwnerIdAndName(
                currentUser.getId(), name)) {
            return false;
        }

        TodoList list = new TodoList(currentUser.getId(), name);

        todoListRepository.save(list);

        return true;
    }

    public List<TodoList> getUserLists() {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null) {
            return new ArrayList<>();
        }

        return todoListRepository.findAllByOwnerId(currentUser.getId());
    }

    public int getPendingTaskCount(UUID listId) {

        if (!isOwnedList(listId)) {
            return -1;
        }

        return (int) taskRepository.findAllByListId(listId)
                .stream()
                .filter(task ->
                        task.getStatus() == todo.model.TaskStatus.PENDING)
                .count();
    }

    public boolean deleteList(UUID listId) {

        if (!isOwnedList(listId)) {
            return false;
        }

        if (taskRepository.countByListId(listId) > 0) {
            return false;
        }

        todoListRepository.deleteById(listId);

        return true;
    }

    public boolean isOwnedList(UUID listId) {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null || listId == null) {
            return false;
        }

        TodoList list = todoListRepository.findById(listId)
                .orElse(null);

        return list != null
                && list.getOwnerId().equals(currentUser.getId());
    }

    public TodoList findList(UUID listId) {

        if (!isOwnedList(listId)) {
            return null;
        }

        return todoListRepository.findById(listId)
                .orElse(null);
    }


    public int getTaskCount(UUID listId) {

        if (!isOwnedList(listId)) {
            return -1;
        }

        return taskRepository.countByListId(listId);
    }
}