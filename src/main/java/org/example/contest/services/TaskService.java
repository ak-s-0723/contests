package org.example.contest.services;

import org.example.contest.dtos.TaskRequestDto;
import org.example.contest.dtos.TaskResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    public TaskResponseDto createTask(TaskRequestDto dto) {
       return null;
    }

    public List<TaskResponseDto> getCompletedTasks() {
        return null;
    }

    public List<TaskResponseDto> getPendingTasks() {
        return null;
    }
}
