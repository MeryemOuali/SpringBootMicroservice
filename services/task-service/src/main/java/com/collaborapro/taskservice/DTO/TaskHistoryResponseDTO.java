package com.collaborapro.taskservice.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskHistoryResponseDTO {
    private Long id;
    private String actionType;
    private String previousValue;
    private String newValue;
    private Long userId;
    private LocalDateTime timestamp;
}