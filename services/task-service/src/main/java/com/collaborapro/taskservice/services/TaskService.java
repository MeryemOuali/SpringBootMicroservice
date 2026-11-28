package com.collaborapro.taskservice.services;

import com.collaborapro.taskservice.DTO.*;
import com.collaborapro.taskservice.entities.*;
import com.collaborapro.taskservice.enums.*;
import com.collaborapro.taskservice.exceptions.ResourceNotFoundException;
import com.collaborapro.taskservice.mapper.TaskMapper;
import com.collaborapro.taskservice.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;
    private final CommentRepository commentRepository;
    private final FileAttachmentRepository fileAttachmentRepository;
    private final TaskHistoryRepository taskHistoryRepository;
    private final TaskMapper taskMapper;



    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        if (requestDTO.getProjectId() == null || requestDTO.getCreatorId() == null) {
            throw new IllegalArgumentException("Les champs projectId et creatorId sont obligatoires.");
        }

        Task task = taskMapper.toEntity(requestDTO);
        Task savedTask = taskRepository.save(task);

        recordHistory(savedTask, "CREATION", null, savedTask.getTitle(), savedTask.getCreatorId());

        return taskMapper.toResponseDTO(savedTask);
    }

    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long taskId) {
        Task task = findTaskOrThrow(taskId);
        return taskMapper.toResponseDTO(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByAssignee(Long assigneeId) {
        return taskRepository.findByAssigneeId(assigneeId).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByProjectAndStatus(Long projectId, TaskStatus status) {
        return taskRepository.findByProjectIdAndStatus(projectId, status).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TaskResponseDTO updateTask(Long taskId, TaskRequestDTO requestDTO, Long actorUserId) {
        Task existing = findTaskOrThrow(taskId);

        if (requestDTO.getTitle() != null) {
            existing.setTitle(requestDTO.getTitle());
        }
        if (requestDTO.getDescription() != null) {
            existing.setDescription(requestDTO.getDescription());
        }
        if (requestDTO.getDueDate() != null) {
            existing.setDueDate(requestDTO.getDueDate());
        }
        if (requestDTO.getPriority() != null && existing.getPriority() != requestDTO.getPriority()) {
            String oldPriority = existing.getPriority().name();
            existing.setPriority(requestDTO.getPriority());
            recordHistory(existing, "PRIORITY_CHANGE", oldPriority, requestDTO.getPriority().name(),
                    actorUserId != null ? actorUserId : existing.getCreatorId());
        }
        if (requestDTO.getStatus() != null && existing.getStatus() != requestDTO.getStatus()) {
            String oldStatus = existing.getStatus().name();
            existing.setStatus(requestDTO.getStatus());
            recordHistory(existing, "STATUS_CHANGE", oldStatus, requestDTO.getStatus().name(),
                    actorUserId != null ? actorUserId : existing.getCreatorId());
        }
        if (requestDTO.getAssigneeId() != null && !Objects.equals(existing.getAssigneeId(), requestDTO.getAssigneeId())) {
            String oldAssignee = existing.getAssigneeId() != null ? existing.getAssigneeId().toString() : "UNASSIGNED";
            existing.setAssigneeId(requestDTO.getAssigneeId());
            recordHistory(existing, "ASSIGNEE_CHANGE", oldAssignee, requestDTO.getAssigneeId().toString(),
                    actorUserId != null ? actorUserId : existing.getCreatorId());
        }

        Task updated = taskRepository.save(existing);
        return taskMapper.toResponseDTO(updated);
    }

    public TaskResponseDTO updateStatus(Long taskId, TaskStatus newStatus, Long userId) {
        Task task = findTaskOrThrow(taskId);
        if (task.getStatus() != newStatus) {
            String previousStatus = task.getStatus().name();
            task.setStatus(newStatus);
            taskRepository.save(task);
            recordHistory(task, "STATUS_CHANGE", previousStatus, newStatus.name(), userId);
        }
        return taskMapper.toResponseDTO(task);
    }

    public TaskResponseDTO assignUser(Long taskId, Long assigneeId, Long userId) {
        Task task = findTaskOrThrow(taskId);
        if (!Objects.equals(task.getAssigneeId(), assigneeId)) {
            String previousAssignee = task.getAssigneeId() != null ? task.getAssigneeId().toString() : "UNASSIGNED";
            task.setAssigneeId(assigneeId);
            taskRepository.save(task);
            recordHistory(task, "ASSIGNEE_CHANGE", previousAssignee,
                    assigneeId != null ? assigneeId.toString() : "UNASSIGNED", userId);
        }
        return taskMapper.toResponseDTO(task);
    }

    public void deleteTask(Long taskId) {
        Task task = findTaskOrThrow(taskId);
        taskRepository.delete(task);
    }



    public CommentResponseDTO addComment(Long taskId, CommentRequestDTO requestDTO) {
        Task task = findTaskOrThrow(taskId);
        Comment comment = taskMapper.toEntity(requestDTO, task);
        Comment saved = commentRepository.save(comment);
        return taskMapper.toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDTO> getCommentsByTask(Long taskId) {
        findTaskOrThrow(taskId);
        return commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Méthode UML : +edit()
    public CommentResponseDTO editComment(Long commentId, String newContent) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire introuvable avec l'ID : " + commentId));
        comment.setContent(newContent);
        return taskMapper.toResponseDTO(commentRepository.save(comment));
    }

    // Méthode UML : +delete()
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire introuvable avec l'ID : " + commentId));
        commentRepository.delete(comment);
    }



    public FileAttachmentResponseDTO addAttachment(Long taskId, FileAttachmentRequestDTO requestDTO) {
        Task task = findTaskOrThrow(taskId);
        FileAttachment attachment = taskMapper.toEntity(requestDTO, task);
        FileAttachment saved = fileAttachmentRepository.save(attachment);

        recordHistory(task, "ATTACHMENT_ADDED", null, saved.getFileName(), saved.getUploadedBy());

        return taskMapper.toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<FileAttachmentResponseDTO> getAttachmentsByTask(Long taskId) {
        findTaskOrThrow(taskId);
        return fileAttachmentRepository.findByTaskId(taskId).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteAttachment(Long attachmentId) {
        FileAttachment attachment = fileAttachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Pièce jointe introuvable avec l'ID : " + attachmentId));
        fileAttachmentRepository.delete(attachment);
    }


    @Transactional(readOnly = true)
    public List<TaskHistoryResponseDTO> getTaskHistory(Long taskId) {
        findTaskOrThrow(taskId);
        return taskHistoryRepository.findByTaskIdOrderByTimestampDesc(taskId).stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    private Task findTaskOrThrow(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Tâche introuvable avec l'ID : " + taskId));
    }

    private void recordHistory(Task task, String actionType, String previousValue, String newValue, Long userId) {
        TaskHistory history = TaskHistory.builder()
                .task(task)
                .actionType(actionType)
                .previousValue(previousValue)
                .newValue(newValue)
                .userId(userId)
                .build();
        taskHistoryRepository.save(history);
    }
}
