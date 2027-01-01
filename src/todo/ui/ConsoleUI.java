
package todo.ui;

import todo.model.Priority;
import todo.model.Task;
import todo.model.TaskStatus;
import todo.model.TodoList;
import todo.service.TaskService;
import todo.service.TodoListService;
import todo.service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    private final UserService userService;
    private final TodoListService listService;
    private final TaskService taskService;

    public ConsoleUI(
            UserService userService,
            TodoListService listService,
            TaskService taskService
    ) {
        this.userService = userService;
        this.listService = listService;
        this.taskService = taskService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            if (!userService.isLoggedIn()) {
                running = showGuestMenu();
            } else {
                running = showUserMenu();
            }
        }

        System.out.println("Goodbye!");
    }

    private boolean showGuestMenu() {
        System.out.println("\n===== TO DO LIST =====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> register();
            case "2" -> login();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Invalid choice.");
        }

        return true;
    }

    private boolean showUserMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Create list");
        System.out.println("2. View lists");
        System.out.println("3. Delete list");
        System.out.println("4. Add task");
        System.out.println("5. View tasks");
        System.out.println("6. Edit task");
        System.out.println("7. Change task status");
        System.out.println("8. Delete task");
        System.out.println("9. View overdue tasks");
        System.out.println("10. Logout");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> createList();
            case "2" -> viewLists();
            case "3" -> deleteList();
            case "4" -> addTask();
            case "5" -> viewTasks();
            case "6" -> editTask();
            case "7" -> changeTaskStatus();
            case "8" -> deleteTask();
            case "9" -> viewOverdueTasks();
            case "10" -> logout();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Invalid choice.");
        }

        return true;
    }

    private void register() {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userService.register(username, password)) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Registration failed. Check your input.");
        }
    }

    private void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userService.login(username, password)) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private void logout() {
        userService.logout();
        System.out.println("You have logged out.");
    }

    private void createList() {
        System.out.print("List name: ");
        String name = scanner.nextLine();

        if (listService.createList(name)) {
            System.out.println("List created successfully.");
        } else {
            System.out.println("Could not create list.");
        }
    }

    private void viewLists() {
        List<TodoList> lists = listService.getUserLists();

        if (lists.isEmpty()) {
            System.out.println("You have no lists.");
            return;
        }

        for (TodoList list : lists) {
            System.out.println("\nID: " + list.getId());
            System.out.println("Name: " + list.getName());
            System.out.println(
                    "Pending tasks: "
                            + listService.getPendingTaskCount(list.getId())
            );
        }
    }

    private void deleteList() {
        System.out.print("List ID: ");
        UUID listId = readUUID();

        if (listId == null) {
            return;
        }

        if (!listService.isOwnedList(listId)) {
            System.out.println("Item not found.");
            return;
        }

        if (listService.getTaskCount(listId) > 0) {
            System.out.println(
                    "Cannot delete this list because it contains tasks."
            );
            return;
        }

        if (listService.deleteList(listId)) {
            System.out.println("List deleted successfully.");
        }
    }

    private void addTask() {
        System.out.print("List ID: ");
        UUID listId = readUUID();

        if (listId == null) {
            return;
        }

        System.out.print("Title: ");
        String title = scanner.nextLine();

        Priority priority = readPriority();

        if (priority == null) {
            return;
        }

        LocalDate dueDate = readDueDate();

        if (dueDate == INVALID_DATE) {
            return;
        }

        if (taskService.addTask(listId, title, priority, dueDate)) {
            System.out.println("Task added successfully.");
        } else {
            System.out.println("Could not add task.");
        }
    }

    private void viewTasks() {
        System.out.print("List ID: ");
        UUID listId = readUUID();

        if (listId == null) {
            return;
        }

        if (!listService.isOwnedList(listId)) {
            System.out.println("Item not found.");
            return;
        }

        List<Task> tasks = taskService.getTasks(listId);

        if (tasks.isEmpty()) {
            System.out.println("This list has no tasks.");
            return;
        }

        for (Task task : tasks) {
            printTask(task);
        }
    }

    private void editTask() {
        System.out.print("Task ID: ");
        UUID taskId = readUUID();

        if (taskId == null) {
            return;
        }

        System.out.print("New title: ");
        String title = scanner.nextLine();

        Priority priority = readPriority();

        if (priority == null) {
            return;
        }

        LocalDate dueDate = readDueDate();

        if (dueDate == INVALID_DATE) {
            return;
        }

        if (taskService.updateTask(taskId, title, priority, dueDate)) {
            System.out.println("Task updated successfully.");
        } else {
            System.out.println("Could not update task.");
        }
    }

    private void changeTaskStatus() {
        System.out.print("Task ID: ");
        UUID taskId = readUUID();

        if (taskId == null) {
            return;
        }

        System.out.println("1. Pending");
        System.out.println("2. Completed");
        System.out.print("New status: ");

        String choice = scanner.nextLine().trim();

        TaskStatus status;

        if (choice.equals("1")) {
            status = TaskStatus.PENDING;
        } else if (choice.equals("2")) {
            status = TaskStatus.COMPLETED;
        } else {
            System.out.println("Invalid status.");
            return;
        }

        if (taskService.changeTaskStatus(taskId, status)) {
            System.out.println("Task status updated.");
        } else {
            System.out.println("Could not change task status.");
        }
    }

    private void deleteTask() {
        System.out.print("Task ID: ");
        UUID taskId = readUUID();

        if (taskId == null) {
            return;
        }

        System.out.print("Are you sure? (y/n): ");
        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        if (taskService.deleteTask(taskId)) {
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    private void viewOverdueTasks() {
        List<Task> tasks = taskService.getOverdueTasks();

        if (tasks.isEmpty()) {
            System.out.println("No overdue tasks.");
            return;
        }

        for (Task task : tasks) {
            TodoList list = taskService.getTaskList(task.getId());

            if (list != null) {
                System.out.println("\nList: " + list.getName());
                printTask(task);
            }
        }
    }

    private void printTask(Task task) {
        System.out.println("\nID: " + task.getId());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Priority: " + task.getPriority());

        System.out.println(
                "Due date: "
                        + (task.getDueDate() == null
                        ? "بدون مهلت"
                        : task.getDueDate())
        );

        System.out.println("Status: " + task.getStatus());
    }

    private UUID readUUID() {
        String value = scanner.nextLine().trim();

        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID.");
            return null;
        }
    }

    private Priority readPriority() {
        System.out.println("Priority:");
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        return switch (choice) {
            case "1" -> Priority.LOW;
            case "2" -> Priority.MEDIUM;
            case "3" -> Priority.HIGH;
            default -> {
                System.out.println("Invalid priority.");
                yield null;
            }
        };
    }

    private LocalDate readDueDate() {
        System.out.print("Due date (YYYY-MM-DD), or leave empty: ");

        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            return null;
        }

        try {
            LocalDate date = LocalDate.parse(value);

            if (date.isBefore(LocalDate.now())) {
                System.out.println("Due date cannot be before today.");
                return INVALID_DATE;
            }

            return date;

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date.");
            return INVALID_DATE;
        }
    }
    private static final LocalDate INVALID_DATE =
            LocalDate.of(1, 1, 1);
}
