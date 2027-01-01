# Repository Contracts

## 1. UserRepository

| Method | Contract |
|---|---|
| `save(User user)` | Saves a user. If the user ID already exists, the stored user is replaced. |
| `findByUsername(String username)` | Returns the user with the specified username. Returns `Optional.empty()` if no user exists. |
| `findById(UUID id)` | Returns the user with the specified ID. Returns `Optional.empty()` if no user exists. |
| `existsByUsername(String username)` | Returns true if a user with the specified username exists; otherwise, returns false. |

## 2. TodoListRepository

| Method | Contract |
|---|---|
| `save(TodoList todoList)` | Saves a todo list. If the list ID already exists, the stored list is replaced. |
| `findById(UUID id)` | Returns the list with the specified ID. Returns `Optional.empty()` if no list exists. |
| `findAllByOwnerId(UUID ownerId)` | Returns all lists belonging to the specified user. Returns an empty list if no lists exist. |
| `existsByOwnerIdAndName(UUID ownerId, String name)` | Checks whether the specified user already has a list with the given name. |
| `deleteById(UUID id)` | Removes the list with the specified ID if it exists. |

## 3. TaskRepository

| Method | Contract |
|---|---|
| `save(Task task)` | Saves a task. If the task ID already exists, the stored task is replaced. |
| `findById(UUID id)` | Returns the task with the specified ID. Returns `Optional.empty()` if no task exists. |
| `findAllByListId(UUID listId)` | Returns all tasks belonging to the specified list. Returns an empty list if no tasks exist. |
| `findAllByOwnerId(UUID ownerId)` | Returns all tasks belonging to lists owned by the specified user. Returns an empty list if no tasks exist. |
| `countByListId(UUID listId)` | Returns the total number of tasks in the specified list. Returns zero if the list has no tasks. |
| `deleteById(UUID id)` | Removes the task with the specified ID if it exists. |

## General Repository Rules

- Repository interfaces define data access contracts.
- Services depend on repository interfaces rather than concrete implementations.
- In-memory repositories implement the repository interfaces.
- A missing single result is represented by `Optional.empty()`.
- A query returning multiple results returns an empty collection when no matching records exist.
- A missing result is not treated as a data access exception.
- Ownership validation and business rules are handled by the service layer.