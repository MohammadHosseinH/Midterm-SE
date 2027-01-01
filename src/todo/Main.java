
package todo;

import todo.service.TaskService;
import todo.service.TodoListService;
import todo.service.UserService;
import todo.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        TodoListService listService =
                new TodoListService(userService);

        TaskService taskService =
                new TaskService(userService, listService);

        ConsoleUI consoleUI =
                new ConsoleUI(
                        userService,
                        listService,
                        taskService
                );

        consoleUI.start();
    }
}
