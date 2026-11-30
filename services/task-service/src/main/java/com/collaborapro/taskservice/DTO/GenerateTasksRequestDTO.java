package com.collaborapro.taskservice.DTO;

import lombok.Data;

@Data
public class GenerateTasksRequestDTO {
    private Long projectId;
    private String projectDescription;
    private Integer maxTasks = 5;
}
