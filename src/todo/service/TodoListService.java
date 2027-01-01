package todo.service;

import todo.model.TodoList;
import todo.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TodoListService {

    private final UserService userService;

    private final Map<UUID, TodoList> lists = new HashMap<>();

    // Number of all tasks in each list
    private final Map<UUID, Integer> taskCounts = new HashMap<>();

    // Number of pending tasks in each list
    private final Map<UUID, Integer> pendingCounts = new HashMap<>();

    public TodoListService(UserService userService) {
        this.userService = userService;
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

        for (TodoList list : lists.values()) {
            if (list.getOwnerId().equals(currentUser.getId())
                    && list.getName().equals(name)) {
                return false;
            }
        }

        TodoList list = new TodoList(currentUser.getId(), name);

        lists.put(list.getId(), list);
        taskCounts.put(list.getId(), 0);
        pendingCounts.put(list.getId(), 0);

        return true;
    }

    public List<TodoList> getUserLists() {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null) {
            return new ArrayList<>();
        }

        List<TodoList> result = new ArrayList<>();

        for (TodoList list : lists.values()) {
            if (list.getOwnerId().equals(currentUser.getId())) {
                result.add(list);
            }
        }

        return result;
    }

    public int getPendingTaskCount(UUID listId) {

        if (!isOwnedList(listId)) {
            return -1;
        }

        return pendingCounts.get(listId);
    }

    public boolean deleteList(UUID listId) {

        if (!isOwnedList(listId)) {
            return false;
        }

        if (taskCounts.get(listId) > 0) {
            return false;
        }

        lists.remove(listId);
        taskCounts.remove(listId);
        pendingCounts.remove(listId);

        return true;
    }

    public boolean isOwnedList(UUID listId) {

        User currentUser = userService.getCurrentUser();

        if (currentUser == null || listId == null) {
            return false;
        }

        TodoList list = lists.get(listId);

        return list != null
                && list.getOwnerId().equals(currentUser.getId());
    }

    public TodoList findList(UUID listId) {

        if (!isOwnedList(listId)) {
            return null;
        }

        return lists.get(listId);
    }

    // These methods will be used by TaskService.

    public void registerTask(UUID listId) {

        taskCounts.put(
                listId,
                taskCounts.get(listId) + 1
        );

        pendingCounts.put(
                listId,
                pendingCounts.get(listId) + 1
        );
    }

    public void unregisterTask(UUID listId, boolean wasPending) {

        taskCounts.put(
                listId,
                taskCounts.get(listId) - 1
        );

        if (wasPending) {
            pendingCounts.put(
                    listId,
                    pendingCounts.get(listId) - 1
            );
        }
    }

    public void updatePendingCount(UUID listId, boolean isNowPending) {

        int currentCount = pendingCounts.get(listId);

        if (isNowPending) {
            pendingCounts.put(listId, currentCount + 1);
        } else {
            pendingCounts.put(listId, currentCount - 1);
        }
    }


    public int getTaskCount(UUID listId) {

        if (!isOwnedList(listId)) {
            return -1;
        }

        return taskCounts.get(listId);
    }
}