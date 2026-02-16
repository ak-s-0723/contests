package org.example.contest.services;

import org.example.contest.dtos.TodoRequestDto;
import org.example.contest.dtos.TodoResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    public TodoResponseDto createTodo(TodoRequestDto dto) {
       return null;
    }

    public List<TodoResponseDto> getCompletedTodos() {
        return null;
    }

    public List<TodoResponseDto> getPendingTodos() {
        return null;
    }
}
