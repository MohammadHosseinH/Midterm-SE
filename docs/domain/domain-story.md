
# Domain Story - To Do List

## Actors

1. Guest: A visitor who has not authenticated.
2. Authenticated User: A user who has successfully logged in.

## Work Objects

1. User Account
2. Todo List
3. Task
4. Password
5. Priority
6. Task Status
7. Due Date

## Main Domain Story

### Account Management

1. Guest submits a username and password.
2. System validates the registration information.
3. System creates a user account.
4. Guest submits login credentials.
5. System authenticates the user.
6. System creates an authenticated session.
7. Authenticated User requests logout.
8. System terminates the session.

### Todo List Management

9. Authenticated User submits a list name.
10. System validates the list name.
11. System creates a Todo List owned by the user.
12. Authenticated User requests their lists.
13. System retrieves the user's lists.
14. System calculates pending task counts.
15. System displays lists and pending counts.
16. Authenticated User requests deletion of a list.
17. System checks whether the list is empty.
18. System deletes the empty list.

### Task Management

19. Authenticated User selects one of their lists.
20. Authenticated User submits task information.
21. System validates task information.
22. System creates a pending Task.
23. Authenticated User requests tasks of a list.
24. System retrieves and displays task details.
25. Authenticated User submits changes to a pending task.
26. System validates all new values.
27. System updates the task.
28. Authenticated User requests a status change.
29. System changes the task status.
30. Authenticated User requests task deletion.
31. System asks for deletion confirmation.
32. System deletes the task after confirmation.
33. Authenticated User requests overdue tasks.
34. System retrieves overdue pending tasks.
35. System sorts tasks by due date and task ID.
36. System displays overdue tasks with their list names.

## Domain Rules

- Every user can access only their own lists and tasks.
- Every task belongs to exactly one list.
- A list can be deleted only when it has no tasks.
- A completed task cannot be edited.
- A task can be deleted in either status.
- Failed operations must not change stored data.
- Overdue tasks must be pending and have a due date before today.
