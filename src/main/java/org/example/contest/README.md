# Task App

### Requirements
1. You need to implement add 3 APIs
  - An API with endpoint `/tasks` to create a Task with title and completion status and return 201 in case of success.
  - An API with endpoint `/tasks/pending` to return all Tasks which are pending.
  - An API with endpoint `/tasks/completed` to return all Tasks which are completed.
  - Response will be in form of TaskResponseDto

2. You also need to add implement below methods in Task Service
  - `createTask` 
     - First check if title is not blank or null in request, otherwise throw IllegalArgumentException("Title is required")
     - Then create a new Task, persist into database and return response.
  - `getCompletedTasks`
     - Get All Tasks which are completed.
  - `getPendingTasks`
     - Get All Tasks which are not completed


### Hints
- You don't need to change anything in models or dtos.
- You don't need to add any dependency or create any new file.