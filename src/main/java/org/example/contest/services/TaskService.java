package org.example.contest.services;

import org.example.contest.dtos.TaskRequestDto;
import org.example.contest.dtos.TaskResponseDto;
import org.example.contest.models.Task;
import org.example.contest.repos.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Autowired
    private TaskRepo taskRepo;

    public TaskResponseDto createTask(TaskRequestDto dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        boolean completed = dto.getCompleted() != null && dto.getCompleted();

        Task task = new Task(dto.getTitle(), completed);
        Task saved = taskRepo.save(task);

        return new TaskResponseDto(saved.getId(), saved.getTitle(), saved.isCompleted());
    }

    public List<TaskResponseDto> getCompletedTasks() {
        return taskRepo.findByCompleted(true)
                .stream()
                .map(t -> new TaskResponseDto(t.getId(), t.getTitle(), t.isCompleted()))
                .collect(Collectors.toList());
    }

    public List<TaskResponseDto> getPendingTasks() {
        return taskRepo.findByCompleted(false)
                .stream()
                .map(t -> new TaskResponseDto(t.getId(), t.getTitle(), t.isCompleted()))
                .collect(Collectors.toList());
    }
}
