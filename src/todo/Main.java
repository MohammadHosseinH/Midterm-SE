package todo;

import todo.model.TodoList;
import todo.service.TodoListService;
import todo.service.UserService;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();
        TodoListService listService =
                new TodoListService(userService);

        userService.register("student", "12345678");
        userService.login("student", "12345678");

        System.out.println("Create list:");
        System.out.println(listService.createList("University"));

        System.out.println("\nUser lists:");

        for (TodoList list : listService.getUserLists()) {
            System.out.println("ID: " + list.getId());
            System.out.println("Name: " + list.getName());
            System.out.println(
                    "Pending tasks: "
                            + listService.getPendingTaskCount(list.getId())
            );
        }

        System.out.println("\nDelete list:");
        TodoList list = listService.getUserLists().get(0);

        System.out.println(listService.deleteList(list.getId()));

        System.out.println("\nRemaining lists:");
        System.out.println(listService.getUserLists().size());
    }
}