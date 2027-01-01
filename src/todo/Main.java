package todo;

import todo.model.Priority;
import todo.model.Task;
import todo.model.TaskStatus;
import todo.model.TodoList;
import todo.service.TaskService;
import todo.service.TodoListService;
import todo.service.UserService;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();
        TodoListService listService =
                new TodoListService(userService);

        TaskService taskService =
                new TaskService(userService, listService);

        userService.register("student", "12345678");
        userService.login("student", "12345678");

        listService.createList("University");

        TodoList list = listService.getUserLists().get(0);

        System.out.println("Add task:");
        System.out.println(
                taskService.addTask(
                        list.getId(),
                        "Study Java",
                        Priority.HIGH,
                        LocalDate.now().plusDays(2)
                )
        );

        System.out.println("\nTasks:");

        for (Task task : taskService.getTasks(list.getId())) {
            System.out.println("ID: " + task.getId());
            System.out.println("Title: " + task.getTitle());
            System.out.println("Priority: " + task.getPriority());
            System.out.println("Status: " + task.getStatus());
        }

        Task task = taskService.getTasks(list.getId()).get(0);

        System.out.println("\nPending count:");
        System.out.println(
                listService.getPendingTaskCount(list.getId())
        );

        System.out.println("\nComplete task:");
        System.out.println(
                taskService.changeTaskStatus(
                        task.getId(),
                        TaskStatus.COMPLETED
                )
        );

        System.out.println("\nPending count after completion:");
        System.out.println(
                listService.getPendingTaskCount(list.getId())
        );

        System.out.println("\nDelete task:");
        System.out.println(taskService.deleteTask(task.getId()));

        System.out.println("\nDelete list:");
        System.out.println(listService.deleteList(list.getId()));
    }
}