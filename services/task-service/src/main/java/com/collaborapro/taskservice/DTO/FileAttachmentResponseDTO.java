package com.collaborapro.taskservice.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileAttachmentResponseDTO {
    private Long id;
    private String fileName;
    private String fileUrl;
    private Long uploadedBy;
    private Long fileSize;
    private LocalDateTime uploadedAt;
}
