package org.example.contest.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.contest.dtos.TodoRequestDto;
import org.example.contest.dtos.TodoResponseDto;
import org.example.contest.services.TodoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(controllers = TodoController.class)
public class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TodoService todoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTodo_shouldReturn201AndTodo() throws Exception {
        TodoRequestDto request = new TodoRequestDto();
        request.setTitle("Write MVC Test");
        request.setCompleted(false);

        TodoResponseDto response = new TodoResponseDto(10L, "Write MVC Test", false);

        Mockito.when(todoService.createTodo(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10L))
                .andExpect(jsonPath("$.title").value("Write MVC Test"))
                .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void getCompletedTodos_shouldReturnOnlyCompleted() throws Exception {
        List<TodoResponseDto> completed = List.of(
                new TodoResponseDto(1L, "Done 1", true),
                new TodoResponseDto(2L, "Done 2", true)
        );

        Mockito.when(todoService.getCompletedTodos()).thenReturn(completed);

        mockMvc.perform(get("/todos/completed"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].completed").value(true))
                .andExpect(jsonPath("$[1].completed").value(true));
    }

    @Test
    void getPendingTodos_shouldReturnOnlyPending() throws Exception {
        List<TodoResponseDto> pending = List.of(
                new TodoResponseDto(3L, "Pending 1", false)
        );

        Mockito.when(todoService.getPendingTodos()).thenReturn(pending);

        mockMvc.perform(get("/todos/pending"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].completed").value(false));
    }

    @Test
    void createTodo_shouldFailWhenRequestBodyMissing() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

}
