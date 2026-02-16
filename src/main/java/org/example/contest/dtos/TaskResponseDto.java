package org.example.contest.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TaskResponseDto {
    private Long id;
    private String title;
    private boolean completed;

    public TaskResponseDto(Long id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }
}
