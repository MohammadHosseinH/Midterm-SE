# Object Diagram

```plantuml
@startuml
object "user1 : User" as user1 {
    id = "U-001"
    username = "mohammad"
    passwordHash = "hashed-value"
}

object "hash1 : PasswordHash" as hash1 {
    value = "hashed-value"
}

object "list1 : TodoList" as list1 {
    id = "L-001"
    ownerId = "U-001"
    name = "University"
}

object "list2 : TodoList" as list2 {
    id = "L-002"
    ownerId = "U-001"
    name = "Personal"
}

object "task1 : Task" as task1 {
    id = "T-001"
    listId = "L-001"
    title = "Study Java"
    priority = "HIGH"
    dueDate = "2027-01-05"
    status = "PENDING"
}

object "task2 : Task" as task2 {
    id = "T-002"
    listId = "L-001"
    title = "Read Chapter 3"
    priority = "MEDIUM"
    dueDate = "2027-01-08"
    status = "COMPLETED"
}

object "task3 : Task" as task3 {
    id = "T-003"
    listId = "L-002"
    title = "Buy groceries"
    priority = "LOW"
    dueDate = null
    status = "PENDING"
}

user1 *-- hash1
user1 -- list1
user1 -- list2
list1 -- task1
list1 -- task2
list2 -- task3
@enduml
```