package com.collaborapro.taskservice.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileAttachmentRequestDTO {
    private String fileName;
    private String fileUrl;
    private Long uploadedBy;
    private Long fileSize;
}
