
# Domain Model

## Entities

### User
Represents an application account.

Fields:
- id: UUID
- username: String
- passwordHash: PasswordHash

### TodoList
Represents a task collection owned by a user.

Fields:
- id: UUID
- ownerId: UUID
- name: String

### Task
Represents an individual task.

Fields:
- id: UUID
- listId: UUID
- title: String
- priority: Priority
- dueDate: LocalDate (nullable)
- status: TaskStatus

## Value Objects and Enumerations

### PasswordHash
Stores the hashed password representation.

### Priority
- LOW
- MEDIUM
- HIGH

### TaskStatus
- PENDING
- COMPLETED

## Relationships

- One User owns zero or more TodoLists.
- Each TodoList belongs to exactly one User.
- One TodoList contains zero or more Tasks.
- Each Task belongs to exactly one TodoList.
- Every User has exactly one PasswordHash.

## Identity

All entities use UUID identifiers.

## Class Diagram

[Insert Mermaid class diagram here]


![img.png](img.png)