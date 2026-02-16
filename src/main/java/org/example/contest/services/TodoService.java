package org.example.contest.services;

import org.example.contest.dtos.TodoRequestDto;
import org.example.contest.dtos.TodoResponseDto;
import org.example.contest.models.Todo;
import org.example.contest.repos.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {

    @Autowired
    private TodoRepo todoRepo;

    public TodoResponseDto createTodo(TodoRequestDto dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        boolean completed = dto.getCompleted() != null && dto.getCompleted();

        Todo todo = new Todo(dto.getTitle(), completed);
        Todo saved = todoRepo.save(todo);

        return new TodoResponseDto(saved.getId(), saved.getTitle(), saved.isCompleted());
    }

    public List<TodoResponseDto> getCompletedTodos() {
        return todoRepo.findByCompleted(true)
                .stream()
                .map(t -> new TodoResponseDto(t.getId(), t.getTitle(), t.isCompleted()))
                .collect(Collectors.toList());
    }

    public List<TodoResponseDto> getPendingTodos() {
        return todoRepo.findByCompleted(false)
                .stream()
                .map(t -> new TodoResponseDto(t.getId(), t.getTitle(), t.isCompleted()))
                .collect(Collectors.toList());
    }
}
