package todo;

import todo.service.UserService;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        System.out.println("Register:");
        System.out.println(
                userService.register("student", "12345678")
        );

        System.out.println("Login:");
        System.out.println(
                userService.login("student", "12345678")
        );

        System.out.println("Current user:");
        System.out.println(
                userService.getCurrentUser().getUsername()
        );

        System.out.println("Logout:");
        userService.logout();

        System.out.println("Logged in:");
        System.out.println(userService.isLoggedIn());
    }
}