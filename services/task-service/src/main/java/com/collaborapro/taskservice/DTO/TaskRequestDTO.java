package com.collaborapro.taskservice.DTO;

import com.collaborapro.taskservice.enums.Priority;
import com.collaborapro.taskservice.enums.TaskStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskRequestDTO {
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    private LocalDate dueDate;
    private Long projectId;
    private Long assigneeId;
    private Long creatorId;
}