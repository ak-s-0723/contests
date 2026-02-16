# Todo App

### Requirements
1. You need to implement add 3 APIs
  - An API with endpoint `/todos` to create a Todo with title and completion status and return 201 in case of success.
  - An API with endpoint `/todos/pending` to return all Todos which are pending.
  - An API with endpoint `/todos/completed` to return all Todos which are completed.
  - Response will be in form of TodoResponseDto

2. You also need to add implement below methods in Todo Service
  - `createTodo` 
     - First check if title is not blank or null in request, otherwise throw IllegalArgumentException("Title is required")
     - Then create a new Todo, persist into database and return response.
  - `getCompletedTodos`
     - Get All Todos which are completed.
  - `getPendingTodos`
     - Get All Todos which are not completed


### Hints
- You don't need to change anything in models or dtos.
- You don't need to add any dependency or create any new file.