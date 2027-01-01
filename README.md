# To Do List Management System

A Java-based command-line application for managing daily tasks and to-do lists.

## Project Information

| Field | Value |
|---|---|
| Course | Software Design Principles |
| Project | Midterm Practical Project |
| Student Name | Mohammad Hossein Hashemi |
| Student ID | 40213031 |
| Programming Language | Java 21 |
| Architecture | Layered Architecture |
| Data Storage | In-Memory |
| User Interface | Command-Line Interface |

## Features

### User Management
- User registration with unique usernames.
- Password validation and hashed password storage.
- User login and logout.

### To-Do List Management
- Create lists with unique names per user.
- View personal lists and pending task counts.
- Delete only empty lists.

### Task Management
- Add tasks to personal lists.
- Set task title, priority, and optional due date.
- View tasks belonging to a list.
- Edit pending tasks.
- Change task status.
- Delete tasks with confirmation.
- View overdue pending tasks.

### Access Control
- Users can access only their own lists and tasks.
- Operations requiring authentication are restricted to logged-in users.

## Technologies

- Java 21
- Java Standard Library
- Git and GitHub
- IntelliJ IDEA

No external frameworks or build tools are required.

## Project Structure

```text
Midterm-SE/
│
├── src/
│   └── todo/
│       ├── Main.java
│       ├── model/
│       ├── repository/
│       │   └── memory/
│       ├── service/
│       └── ui/
│
├── docs/
│   ├── domain/
│   ├── architecture/
│   └── uml/
│
├── .gitignore
└── README.md
```

## How to Run

### Requirements
- Java Development Kit (JDK) 21 or later.
- IntelliJ IDEA or another Java IDE.

### Running in IntelliJ IDEA

1. Clone the repository.
2. Open the project directory in IntelliJ IDEA.
3. Make sure JDK 21 is configured.
4. Locate `src/todo/Main.java`.
5. Run the `main` method.

### Running from Terminal

Compile the source files:

```bash
javac -d out src/todo/Main.java src/todo/model/*.java src/todo/repository/*.java src/todo/repository/memory/*.java src/todo/service/*.java src/todo/ui/*.java
```

Run the application:

```bash
java -cp out todo.Main
```

## Architecture

The application follows a