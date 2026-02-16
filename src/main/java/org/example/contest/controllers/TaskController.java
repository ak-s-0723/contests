package org.example.contest.controllers;

import org.example.contest.dtos.TaskRequestDto;
import org.example.contest.dtos.TaskResponseDto;
import org.example.contest.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody TaskRequestDto dto) {
        TaskResponseDto taskResponseDto = taskService.createTask(dto);
        return new ResponseEntity<>(taskResponseDto, HttpStatus.CREATED);
    }

    @GetMapping("/completed")
    public List<TaskResponseDto> getCompletedTasks() {
        return taskService.getCompletedTasks();
    }

    @GetMapping("/pending")
    public List<TaskResponseDto> getPendingTasks() {
        return taskService.getPendingTasks();
    }
}
