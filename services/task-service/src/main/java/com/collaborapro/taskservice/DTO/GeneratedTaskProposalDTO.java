package com.collaborapro.taskservice.DTO;

import com.collaborapro.taskservice.enums.Priority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedTaskProposalDTO {
    private String title;
    private String description;
    private Priority priority = Priority.MEDIUM;
    private List<SubtaskProposalDTO> subtasks = new ArrayList<>();
}