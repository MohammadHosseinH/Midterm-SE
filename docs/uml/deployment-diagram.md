# Deployment Diagram

```plantuml
@startuml
node "User Computer" {
    artifact "Java 21 Runtime" {
        node "JVM" {
            artifact "ToDoList Application" {
                component "Main"
                component "ConsoleUI"
                component "Service Layer"
                component "Repository Layer"
                component "Domain Model"
            }

            database "In-Memory Storage" {
                component "Users Map"
                component "Todo Lists Map"
                component "Tasks Map"
            }
        }
    }

    device "Terminal" as terminal
}

terminal --> "ConsoleUI" : Input / Output
"Main" --> "ConsoleUI"
"ConsoleUI" --> "Service Layer"
"Service Layer" --> "Repository Layer"
"Repository Layer" --> "In-Memory Storage"
"Service Layer" --> "Domain Model"
@enduml
```