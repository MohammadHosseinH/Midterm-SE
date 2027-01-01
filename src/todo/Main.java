package todo;

import todo.repository.memory.InMemoryTaskRepository;
import todo.repository.memory.InMemoryTodoListRepository;
import todo.repository.memory.InMemoryUserRepository;
import todo.service.TaskService;
import todo.service.TodoListService;
import todo.service.UserService;
import todo.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        InMemoryUserRepository userRepository =
                new InMemoryUserRepository();

        InMemoryTodoListRepository todoListRepository =
                new InMemoryTodoListRepository();

        InMemoryTaskRepository taskRepository =
                new InMemoryTaskRepository(todoListRepository);

        UserService userService =
                new UserService(userRepository);

        TodoListService todoListService =
                new TodoListService(
                        userService,
                        todoListRepository,
                        taskRepository
                );

        TaskService taskService =
                new TaskService(
                        userService,
                        todoListService,
                        taskRepository
                );

        ConsoleUI consoleUI =
                new ConsoleUI(
                        userService,
                        todoListService,
                        taskService
                );

        consoleUI.start();
    }
}