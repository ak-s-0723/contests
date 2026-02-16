package org.example.contest.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.contest.dtos.TaskRequestDto;
import org.example.contest.dtos.TaskResponseDto;
import org.example.contest.services.TaskService;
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


@WebMvcTest(controllers = TaskController.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTask_shouldReturn201AndTask() throws Exception {
        TaskRequestDto request = new TaskRequestDto();
        request.setTitle("Write MVC Test");
        request.setCompleted(false);

        TaskResponseDto response = new TaskResponseDto(10L, "Write MVC Test", false);

        Mockito.when(taskService.createTask(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10L))
                .andExpect(jsonPath("$.title").value("Write MVC Test"))
                .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void getCompletedTasks_shouldReturnOnlyCompleted() throws Exception {
        List<TaskResponseDto> completed = List.of(
                new TaskResponseDto(1L, "Done 1", true),
                new TaskResponseDto(2L, "Done 2", true)
        );

        Mockito.when(taskService.getCompletedTasks()).thenReturn(completed);

        mockMvc.perform(get("/tasks/completed"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].completed").value(true))
                .andExpect(jsonPath("$[1].completed").value(true));
    }

    @Test
    void getPendingTasks_shouldReturnOnlyPending() throws Exception {
        List<TaskResponseDto> pending = List.of(
                new TaskResponseDto(3L, "Pending 1", false)
        );

        Mockito.when(taskService.getPendingTasks()).thenReturn(pending);

        mockMvc.perform(get("/tasks/pending"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].completed").value(false));
    }

    @Test
    void createTask_shouldFailWhenRequestBodyMissing() throws Exception {
        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

}
