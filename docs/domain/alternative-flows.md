
# Alternative Flows

## US-01: Registration
- Missing username: Reject registration.
- Missing password: Reject registration.
- Password shorter than 8 characters: Reject registration.
- Duplicate normalized username: Reject registration.
- Rejected registration must not create an account.

## US-02: Login
- Incorrect username or password: Display an appropriate error.
- User remains unauthenticated.

## US-03: Logout
- After logout, protected operations require authentication.

## Common Rules for US-04 to US-12
- Unauthenticated request: Reject operation.
- Non-existing resource: Display "Not Found".
- Resource belonging to another user: Display "Not Found".
- Rejected operation: Keep all data unchanged.

## US-04: Create List
- Blank trimmed name: Reject.
- Name longer than 40 characters: Reject.
- Duplicate list name for the same user: Reject.

## US-05: View Lists
- No lists: Display an appropriate message.
- Empty list: Display pending count as zero.

## US-06: Delete List
- List contains at least one task: Reject deletion.
- Completed tasks also prevent deletion.

## US-07: Add Task
- Blank title: Reject.
- Title longer than 80 characters: Reject.
- Invalid priority: Reject.
- Invalid or past due date: Reject.
- New task status must be PENDING.

## US-08: View Tasks
- Empty list: Display an appropriate message.
- Task without due date: Display "بدون مهلت".

## US-09: Edit Task
- Completed task: Reject editing.
- Invalid new title, priority, or due date: Reject all changes.
- Removing the due date is allowed.

## US-10: Change Status
- Requested status equals current status: Reject.
- Successful status change updates pending task count.

## US-11: Delete Task
- User confirms: Delete task.
- User cancels: Keep task unchanged.

## US-12: View Overdue Tasks
- Completed tasks: Exclude.
- Tasks without due date: Exclude.
- Tasks due today or in the future: Exclude.
- Sort by oldest due date first.
- For equal due dates, sort by ascending task ID.
