package org.example.contest.controllers;

import org.example.contest.dtos.TodoRequestDto;
import org.example.contest.dtos.TodoResponseDto;
import org.example.contest.services.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping
    public ResponseEntity<TodoResponseDto> createTodo(@RequestBody TodoRequestDto dto) {
        TodoResponseDto todoResponseDto = todoService.createTodo(dto);
        return new ResponseEntity<>(todoResponseDto, HttpStatus.CREATED);
    }

    @GetMapping("/completed")
    public List<TodoResponseDto> getCompletedTodos() {
        return todoService.getCompletedTodos();
    }

    @GetMapping("/pending")
    public List<TodoResponseDto> getPendingTodos() {
        return todoService.getPendingTodos();
    }
}
