# Activity Diagram

```plantuml
@startuml
start

:Display main menu;

while (User is Guest?) is (Yes)
    :Display Guest menu;

    if (Selected action?) then (Register)
        :Read username and password;
        :Validate registration data;
        if (Registration valid?) then (Yes)
            :Create account;
            :Display success message;
        else (No)
            :Display registration error;
        endif
    elseif (Login)
        :Read username and password;
        :Verify credentials;
        if (Credentials valid?) then (Yes)
            :Set current user;
        else (No)
            :Display login error;
        endif
    else (Exit)
        stop
    endif
endwhile (No)

while (User is authenticated?) is (Yes)
    :Display authenticated menu;
    :Read selected operation;

    if (Selected operation?) then (Create list)
        :Read list name;
        :Validate name and uniqueness;
        if (Valid?) then (Yes)
            :Save list;
        else (No)
            :Display error;
        endif

    elseif (View lists)
        :Retrieve user's lists;
        :Display list IDs, names and pending counts;

    elseif (Delete list)
        :Read list ID;
        :Check ownership and existence;
        if (List exists and is empty?) then (Yes)
            :Delete list;
        else (No)
            :Display rejection reason;
        endif

    elseif (Add task)
        :Read list ID and task details;
        :Validate ownership and task data;
        if (Valid?) then (Yes)
            :Create pending task;
            :Save task;
        else (No)
            :Display error;
        endif

    elseif (View tasks)
        :Read list ID;
        :Check list ownership;
        if (List found?) then (Yes)
            :Retrieve and display tasks;
        else (No)
            :Display not found;
        endif

    elseif (Edit task)
        :Read task ID and new details;
        :Check ownership and pending status;
        :Validate all new values;
        if (Valid?) then (Yes)
            :Update task;
        else (No)
            :Reject without changing task;
        endif

    elseif (Change task status)
        :Read task ID and new status;
        :Check ownership and current status;
        if (Status is different?) then (Yes)
            :Update task status;
        else (No)
            :Reject request;
        endif

    elseif (Delete task)
        :Read task ID;
        :Check ownership;
        if (Task found?) then (Yes)
            :Ask for confirmation;
            if (Confirmed?) then (Yes)
                :Delete task;
            else (No)
                :Keep task unchanged;
            endif
        else (No)
            :Display not found;
        endif

    elseif (View overdue tasks)
        :Retrieve user's pending overdue tasks;
        :Sort by due date and task ID;
        :Display tasks with list names;

    else (Logout)
        :Clear current user;
    endif
endwhile (No)

:Return to Guest menu;
stop
@enduml
```