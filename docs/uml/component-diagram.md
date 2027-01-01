# Component Diagram

```plantuml
@startuml
package "Presentation Layer" {
    [ConsoleUI] as UI
}

package "Service Layer" {
    [UserService] as US
    [TodoListService] as LS
    [TaskService] as TS
}

package "Repository Interfaces" {
    interface UserRepository
    interface TodoListRepository
    interface TaskRepository
}

package "In-Memory Repository Layer" {
    [InMemoryUserRepository] as IUR
    [InMemoryTodoListRepository] as ILR
    [InMemoryTaskRepository] as ITR
}

package "Domain Model" {
    [User]
    [PasswordHash]
    [TodoList]
    [Task]
    [Priority]
    [TaskStatus]
}

UI --> US
UI --> LS
UI --> TS

US --> UserRepository
LS --> US
LS --> TodoListRepository
LS --> TaskRepository
TS --> US
TS --> LS
TS --> TaskRepository

IUR ..|> UserRepository
ILR ..|> TodoListRepository
ITR ..|> TaskRepository

ITR --> TodoListRepository

US --> [User]
LS --> [TodoList]
TS --> [Task]
TS --> [Priority]
TS --> [TaskStatus]
[User] --> [PasswordHash]
@enduml
```
