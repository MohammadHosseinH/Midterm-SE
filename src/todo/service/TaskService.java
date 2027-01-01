package todo.service;

import todo.model.Priority;
import todo.model.Task;
import todo.model.TaskStatus;
import todo.model.TodoList;
import todo.model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TaskService {

    private final UserService userService;
    private final TodoListService listService;

    private final Map<UUID, Task> tasks = new HashMap<>();

    public TaskService(
            UserService userService,
            TodoListService listService
    ) {
        this.userService = userService;
        this.listService = listService;
    }

    public boolean addTask(
            UUID listId,
            String title,
            Priority priority,
            LocalDate dueDate
    ) {

        if (!listService.isOwnedList(listId)) {
            return false;
        }

        if (!isValidTaskData(title, priority, dueDate)) {
            return false;
        }

        Task task = new Task(
                listId,
                title.trim(),
                priority,
                dueDate
        );

        tasks.put(task.getId(), task);
        listService.registerTask(listId);

        return true;
    }

    public List<Task> getTasks(UUID listId) {

        if (!listService.isOwnedList(listId)) {
            return new ArrayList<>();
        }

        List<Task> result = new ArrayList<>();

        for (Task task : tasks.values()) {
            if (task.getListId().equals(listId)) {
                result.add(task);
            }
        }

        return result;
    }

    public boolean updateTask(
            UUID taskId,
            String title,
            Priority priority,
            LocalDate dueDate
    ) {

        Task task = findOwnedTask(taskId);

        if (task == null) {
            return false;
        }

        if (task.getStatus() == TaskStatus.COMPLETED) {
            return false;
        }

        if (!isValidTaskData(title, priority, dueDate)) {
            return false;
        }

        task.update(title.trim(), priority, dueDate);

        return true;
    }

    public boolean changeTaskStatus(
            UUID taskId,
            TaskStatus newStatus
    ) {

        Task task = findOwnedTask(taskId);

        if (task == null || newStatus == null) {
            return false;
        }

        if (task.getStatus() == newStatus) {
            return false;
        }

        task.changeStatus(newStatus);

        listService.updatePendingCount(
                task.getListId(),
                newStatus == TaskStatus.PENDING
        );

        return true;
    }

    public boolean deleteTask(UUID taskId) {

        Task task = findOwnedTask(taskId);

        if (task == null) {
            return false;
        }

        boolean wasPending =
                task.getStatus() == TaskStatus.PENDING;

        tasks.remove(taskId);

        listService.unregisterTask(
                task.getListId(),
                wasPending
        );

        return true;
    }

    public List<Task> getOverdueTasks() {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null) {
            return new ArrayList<>();
        }

        LocalDate today = LocalDate.now();

        List<Task> result = new ArrayList<>();

        for (Task task : tasks.values()) {

            TodoList list = listService.findList(task.getListId());

            if (list == null
                    || !list.getOwnerId().equals(currentUser.getId())) {
                continue;
            }

            if (task.getStatus() == TaskStatus.PENDING
                    && task.getDueDate() != null
                    && task.getDueDate().isBefore(today)) {

                result.add(task);
            }
        }

        result.sort(
                Comparator.comparing(Task::getDueDate)
                        .thenComparing(Task::getId)
        );

        return result;
    }

    public TodoList getTaskList(UUID taskId) {

        Task task = findOwnedTask(taskId);

        if (task == null) {
            return null;
        }

        return listService.findList(task.getListId());
    }

    private Task findOwnedTask(UUID taskId) {

        if (taskId == null) {
            return null;
        }

        Task task = tasks.get(taskId);

        if (task == null) {
            return null;
        }

        if (!listService.isOwnedList(task.getListId())) {
            return null;
        }

        return task;
    }

    private boolean isValidTaskData(
            String title,
            Priority priority,
            LocalDate dueDate
    ) {

        if (title == null || priority == null) {
            return false;
        }

        title = title.trim();

        if (title.isEmpty() || title.length() > 80) {
            return false;
        }

        return dueDate == null
                || !dueDate.isBefore(LocalDate.now());
    }
}