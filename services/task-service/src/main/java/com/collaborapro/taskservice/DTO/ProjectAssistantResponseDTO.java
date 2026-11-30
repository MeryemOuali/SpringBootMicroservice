package com.collaborapro.taskservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectAssistantResponseDTO {
    private String answer;
    private int tasksAnalyzed;
    private List<String> referencedTaskTitles;
}