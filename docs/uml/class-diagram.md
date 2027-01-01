# Class Diagram

```plantuml
@startuml
skinparam classAttributeIconSize 0

package "todo.model" {
    class User {
        -UUID id
        -String username
        -PasswordHash passwordHash
        +getId() UUID
        +getUsername() String
        +getPasswordHash() PasswordHash
    }

    class PasswordHash {
        -String value
        +getValue() String
    }

    class TodoList {
        -UUID id
        -UUID ownerId
        -String name
        +getId() UUID
        +getOwnerId() UUID
        +getName() String
        +setName(String name) void
    }

    class Task {
        -UUID id
        -UUID listId
        -String title
        -Priority priority
        -LocalDate dueDate
        -TaskStatus status
        +getId() UUID
        +getListId() UUID
        +getTitle() String
        +getPriority() Priority
        +getDueDate() LocalDate
        +getStatus() TaskStatus
        +update(String title, Priority priority, LocalDate dueDate) void
        +changeStatus(TaskStatus status) void
    }

    enum Priority {
        LOW
        MEDIUM
        HIGH
    }

    enum TaskStatus {
        PENDING
        COMPLETED
    }
}

package "todo.repository" {
    interface UserRepository {
        +save(User user) void
        +findByUsername(String username) Optional
        +findById(UUID id) Optional
        +existsByUsername(String username) boolean
    }

    interface TodoListRepository {
        +save(TodoList todoList) void
        +findById(UUID id) Optional
        +findAllByOwnerId(UUID ownerId) List
        +existsByOwnerIdAndName(UUID ownerId, String name) boolean
        +deleteById(UUID id) void
    }

    interface TaskRepository {
        +save(Task task) void
        +findById(UUID id) Optional
        +findAllByListId(UUID listId) List
        +findAllByOwnerId(UUID ownerId) List
        +countByListId(UUID listId) int
        +deleteById(UUID id) void
    }
}

package "todo.repository.memory" {
    class InMemoryUserRepository
    class InMemoryTodoListRepository
    class InMemoryTaskRepository
}

package "todo.service" {
    class UserService {
        -UserRepository userRepository
        -User currentUser
        +register(String username, String password) boolean
        +login(String username, String password) boolean
        +logout() void
        +getCurrentUser() User
        +isLoggedIn() boolean
    }

    class TodoListService {
        -UserService userService
        -TodoListRepository todoListRepository
        -TaskRepository taskRepository
        +createList(String name) boolean
        +getUserLists() List
        +getPendingTaskCount(UUID listId) int
        +deleteList(UUID listId) boolean
        +isOwnedList(UUID listId) boolean
        +findList(UUID listId) TodoList
        +getTaskCount(UUID listId) int
    }

    class TaskService {
        -UserService userService
        -TodoListService listService
        -TaskRepository taskRepository
        +addTask(UUID listId, String title, Priority priority, LocalDate dueDate) boolean
        +getTasks(UUID listId) List
        +updateTask(UUID taskId, String title, Priority priority, LocalDate dueDate) boolean
        +changeTaskStatus(UUID taskId, TaskStatus newStatus) boolean
        +deleteTask(UUID taskId) boolean
        +getOverdueTasks() List
        +getTaskList(UUID taskId) TodoList
    }
}

package "todo.ui" {
    class ConsoleUI {
        -UserService userService
        -TodoListService todoListService
        -TaskService taskService
        +start() void
    }
}

User *-- PasswordHash
User "1" -- "0..*" TodoList : owns
TodoList "1" -- "0..*" Task : contains
Task --> Priority
Task --> TaskStatus

UserService --> UserRepository
TodoListService --> UserService
TodoListService --> TodoListRepository
TodoListService --> TaskRepository
TaskService --> UserService
TaskService --> TodoListService
TaskService --> TaskRepository

ConsoleUI --> UserService
ConsoleUI --> TodoListService
ConsoleUI --> TaskService

InMemoryUserRepository ..|> UserRepository
InMemoryTodoListRepository ..|> TodoListRepository
InMemoryTaskRepository ..|> TaskRepository
InMemoryTaskRepository --> TodoListRepository
@enduml
```