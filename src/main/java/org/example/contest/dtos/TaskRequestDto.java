package org.example.contest.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TaskRequestDto {
    private String title;
    private Boolean completed;
}
