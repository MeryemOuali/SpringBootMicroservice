package com.collaborapro.taskservice.DTO;


import lombok.Data;

@Data
public class AskProjectAssistantRequestDTO {
    private Long projectId;
    private String question;
}
