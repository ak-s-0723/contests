package org.example.contest.services;


import org.example.contest.dtos.TaskRequestDto;
import org.example.contest.dtos.TaskResponseDto;
import org.example.contest.models.Task;
import org.example.contest.repos.TaskRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {
    @Mock
    private TaskRepo taskRepo;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createTask_shouldSaveAndReturnResponse() {
        // given
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle("Learn Mockito");
        dto.setCompleted(true);

        Task savedTask = new Task("Learn Mockito", true);
        savedTask.setId(1L);

        when(taskRepo.save(any(Task.class))).thenReturn(savedTask);

        // when
        TaskResponseDto response = taskService.createTask(dto);

        // then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Learn Mockito", response.getTitle());
        assertTrue(response.isCompleted());

        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepo, times(1)).save(captor.capture());

        Task captured = captor.getValue();
        assertEquals("Learn Mockito", captured.getTitle());
        assertTrue(captured.isCompleted());
    }

    @Test
    void createTask_shouldDefaultCompletedToFalse_whenNull() {
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle("Default completed");
        dto.setCompleted(null);

        Task savedTask = new Task("Default completed", false);
        savedTask.setId(2L);

        when(taskRepo.save(any(Task.class))).thenReturn(savedTask);

        TaskResponseDto response = taskService.createTask(dto);

        assertFalse(response.isCompleted());
    }

    @Test
    void createTask_shouldThrowException_whenTitleNull() {
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle(null);
        dto.setCompleted(false);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> taskService.createTask(dto)
        );

        assertEquals("Title is required", ex.getMessage());
        verify(taskRepo, never()).save(any());
    }

    @Test
    void createTask_shouldThrowException_whenTitleBlank() {
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle("   ");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> taskService.createTask(dto)
        );

        assertEquals("Title is required", ex.getMessage());
        verify(taskRepo, never()).save(any());
    }

    @Test
    void getCompletedTasks_shouldReturnOnlyCompleted() {
        List<Task> tasks = List.of(
                new Task("Done 1", true),
                new Task("Done 2", true)
        );

        tasks.get(0).setId(1L);
        tasks.get(1).setId(2L);

        when(taskRepo.findByCompleted(true)).thenReturn(tasks);

        List<TaskResponseDto> result = taskService.getCompletedTasks();

        assertEquals(2, result.size());
        assertTrue(result.get(0).isCompleted());
        assertTrue(result.get(1).isCompleted());

        verify(taskRepo, times(1)).findByCompleted(true);
    }

    @Test
    void getPendingTasks_shouldReturnOnlyPending() {
        List<Task> tasks = List.of(
                new Task("Pending 1", false)
        );
        tasks.get(0).setId(3L);

        when(taskRepo.findByCompleted(false)).thenReturn(tasks);

        List<TaskResponseDto> result = taskService.getPendingTasks();

        assertEquals(1, result.size());
        assertFalse(result.get(0).isCompleted());

        verify(taskRepo, times(1)).findByCompleted(false);
    }
}
