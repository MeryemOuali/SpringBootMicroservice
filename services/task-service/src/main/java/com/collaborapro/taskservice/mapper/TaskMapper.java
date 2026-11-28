package com.collaborapro.taskservice.mapper;

import com.collaborapro.taskservice.DTO.*;
import com.collaborapro.taskservice.entities.*;
import com.collaborapro.taskservice.enums.*;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TaskMapper {

    // ==========================================
    // 1. MAPPINGS : TASK
    // ==========================================

    public Task toEntity(TaskRequestDTO dto) {
        if (dto == null) return null;

        return Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus() != null ? dto.getStatus() : TaskStatus.TODO)
                .priority(dto.getPriority() != null ? dto.getPriority() : Priority.MEDIUM)
                .dueDate(dto.getDueDate())
                .projectId(dto.getProjectId())
                .assigneeId(dto.getAssigneeId())
                .creatorId(dto.getCreatorId())
                .build();
    }

    public TaskResponseDTO toResponseDTO(Task task) {
        if (task == null) return null;

        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .projectId(task.getProjectId())
                .assigneeId(task.getAssigneeId())
                .creatorId(task.getCreatorId())
                .comments(mapComments(task.getComments()))
                .attachments(mapAttachments(task.getAttachments()))
                .history(mapHistory(task.getHistory()))
                .build();
    }

    // ==========================================
    // 2. MAPPINGS : COMMENT
    // ==========================================

    public Comment toEntity(CommentRequestDTO dto, Task task) {
        if (dto == null) return null;

        return Comment.builder()
                .content(dto.getContent())
                .authorId(dto.getAuthorId())
                .task(task)
                .build();
    }

    public CommentResponseDTO toResponseDTO(Comment comment) {
        if (comment == null) return null;

        return CommentResponseDTO.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .authorId(comment.getAuthorId())
                .createdAt(comment.getCreatedAt())
                .build();
    }

    // ==========================================
    // 3. MAPPINGS : FILE ATTACHMENT
    // ==========================================

    public FileAttachment toEntity(FileAttachmentRequestDTO dto, Task task) {
        if (dto == null) return null;

        return FileAttachment.builder()
                .fileName(dto.getFileName())
                .fileUrl(dto.getFileUrl())
                .uploadedBy(dto.getUploadedBy())
                .fileSize(dto.getFileSize())
                .task(task)
                .build();
    }

    public FileAttachmentResponseDTO toResponseDTO(FileAttachment attachment) {
        if (attachment == null) return null;

        return FileAttachmentResponseDTO.builder()
                .id(attachment.getId())
                .fileName(attachment.getFileName())
                .fileUrl(attachment.getFileUrl())
                .uploadedBy(attachment.getUploadedBy())
                .fileSize(attachment.getFileSize())
                .uploadedAt(attachment.getUploadedAt())
                .build();
    }

    // ==========================================
    // 4. MAPPINGS : TASK HISTORY
    // ==========================================

    public TaskHistoryResponseDTO toResponseDTO(TaskHistory history) {
        if (history == null) return null;

        return TaskHistoryResponseDTO.builder()
                .id(history.getId())
                .actionType(history.getActionType())
                .previousValue(history.getPreviousValue())
                .newValue(history.getNewValue())
                .userId(history.getUserId())
                .timestamp(history.getTimestamp())
                .build();
    }

    // ==========================================
    // MÉTHODES UTILITAIRES PRIVÉES (Listes)
    // ==========================================

    private List<CommentResponseDTO> mapComments(List<Comment> comments) {
        if (comments == null) return Collections.emptyList();
        return comments.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    private List<FileAttachmentResponseDTO> mapAttachments(List<FileAttachment> attachments) {
        if (attachments == null) return Collections.emptyList();
        return attachments.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    private List<TaskHistoryResponseDTO> mapHistory(List<TaskHistory> historyList) {
        if (historyList == null) return Collections.emptyList();
        return historyList.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }
}
