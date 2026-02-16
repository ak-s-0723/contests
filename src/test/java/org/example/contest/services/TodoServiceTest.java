package org.example.contest.services;


import org.example.contest.dtos.TodoRequestDto;
import org.example.contest.dtos.TodoResponseDto;
import org.example.contest.models.Todo;
import org.example.contest.repos.TodoRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TodoServiceTest {
    @Mock
    private TodoRepo todoRepo;

    @InjectMocks
    private TodoService todoService;

    @Test
    void createTodo_shouldSaveAndReturnResponse() {
        // given
        TodoRequestDto dto = new TodoRequestDto();
        dto.setTitle("Learn Mockito");
        dto.setCompleted(true);

        Todo savedTodo = new Todo("Learn Mockito", true);
        savedTodo.setId(1L);

        when(todoRepo.save(any(Todo.class))).thenReturn(savedTodo);

        // when
        TodoResponseDto response = todoService.createTodo(dto);

        // then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Learn Mockito", response.getTitle());
        assertTrue(response.isCompleted());

        ArgumentCaptor<Todo> captor = ArgumentCaptor.forClass(Todo.class);
        verify(todoRepo, times(1)).save(captor.capture());

        Todo captured = captor.getValue();
        assertEquals("Learn Mockito", captured.getTitle());
        assertTrue(captured.isCompleted());
    }

    @Test
    void createTodo_shouldDefaultCompletedToFalse_whenNull() {
        TodoRequestDto dto = new TodoRequestDto();
        dto.setTitle("Default completed");
        dto.setCompleted(null);

        Todo savedTodo = new Todo("Default completed", false);
        savedTodo.setId(2L);

        when(todoRepo.save(any(Todo.class))).thenReturn(savedTodo);

        TodoResponseDto response = todoService.createTodo(dto);

        assertFalse(response.isCompleted());
    }

    @Test
    void createTodo_shouldThrowException_whenTitleNull() {
        TodoRequestDto dto = new TodoRequestDto();
        dto.setTitle(null);
        dto.setCompleted(false);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> todoService.createTodo(dto)
        );

        assertEquals("Title is required", ex.getMessage());
        verify(todoRepo, never()).save(any());
    }

    @Test
    void createTodo_shouldThrowException_whenTitleBlank() {
        TodoRequestDto dto = new TodoRequestDto();
        dto.setTitle("   ");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> todoService.createTodo(dto)
        );

        assertEquals("Title is required", ex.getMessage());
        verify(todoRepo, never()).save(any());
    }

    @Test
    void getCompletedTodos_shouldReturnOnlyCompleted() {
        List<Todo> todos = List.of(
                new Todo("Done 1", true),
                new Todo("Done 2", true)
        );

        todos.get(0).setId(1L);
        todos.get(1).setId(2L);

        when(todoRepo.findByCompleted(true)).thenReturn(todos);

        List<TodoResponseDto> result = todoService.getCompletedTodos();

        assertEquals(2, result.size());
        assertTrue(result.get(0).isCompleted());
        assertTrue(result.get(1).isCompleted());

        verify(todoRepo, times(1)).findByCompleted(true);
    }

    @Test
    void getPendingTodos_shouldReturnOnlyPending() {
        List<Todo> todos = List.of(
                new Todo("Pending 1", false)
        );
        todos.get(0).setId(3L);

        when(todoRepo.findByCompleted(false)).thenReturn(todos);

        List<TodoResponseDto> result = todoService.getPendingTodos();

        assertEquals(1, result.size());
        assertFalse(result.get(0).isCompleted());

        verify(todoRepo, times(1)).findByCompleted(false);
    }
}
