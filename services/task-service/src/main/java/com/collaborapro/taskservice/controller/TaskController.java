package com.collaborapro.taskservice.controller;

import com.collaborapro.taskservice.DTO.*;
import com.collaborapro.taskservice.enums.TaskStatus;
import com.collaborapro.taskservice.services.TaskService;
import com.collaborapro.taskservice.services.TaskAiGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final TaskAiGenerationService taskAiGenerationService;


    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody TaskRequestDTO requestDTO) {
        return new ResponseEntity<>(taskService.createTask(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getTaskById(taskId));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTasksByProject(projectId));
    }

    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByAssignee(@PathVariable Long assigneeId) {
        return ResponseEntity.ok(taskService.getTasksByAssignee(assigneeId));
    }

    @GetMapping("/project/{projectId}/status")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByProjectAndStatus(
            @PathVariable Long projectId,
            @RequestParam TaskStatus status) {
        return ResponseEntity.ok(taskService.getTasksByProjectAndStatus(projectId, status));
    }
    @PostMapping("/ai/ask")
    public ResponseEntity<ProjectAssistantResponseDTO> askProjectAssistant(
            @RequestBody AskProjectAssistantRequestDTO requestDTO) {
        return ResponseEntity.ok(taskAiGenerationService.askProjectQuestion(requestDTO));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long taskId,
            @RequestBody TaskRequestDTO requestDTO,
            @RequestParam(required = false) Long actorUserId) {
        return ResponseEntity.ok(taskService.updateTask(taskId, requestDTO, actorUserId));
    }

    // Endpoint UML : +updateStatus()
    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TaskResponseDTO> updateStatus(
            @PathVariable Long taskId,
            @RequestParam TaskStatus status,
            @RequestParam Long userId) {
        return ResponseEntity.ok(taskService.updateStatus(taskId, status, userId));
    }

    // Endpoint UML : +assignUser()
    @PatchMapping("/{taskId}/assign")
    public ResponseEntity<TaskResponseDTO> assignUser(
            @PathVariable Long taskId,
            @RequestParam(required = false) Long assigneeId,
            @RequestParam Long userId) {
        return ResponseEntity.ok(taskService.assignUser(taskId, assigneeId, userId));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // 2. ENDPOINTS : COMMENTAIRES (Comment)
    // ==========================================

    @PostMapping("/{taskId}/comments")
    public ResponseEntity<CommentResponseDTO> addComment(
            @PathVariable Long taskId,
            @RequestBody CommentRequestDTO requestDTO) {
        return new ResponseEntity<>(taskService.addComment(taskId, requestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{taskId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getCommentsByTask(taskId));
    }

    @PutMapping("/comments/{commentId}")
    public ResponseEntity<CommentResponseDTO> editComment(
            @PathVariable Long commentId,
            @RequestBody CommentRequestDTO requestDTO) {
        return ResponseEntity.ok(taskService.editComment(commentId, requestDTO.getContent()));
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        taskService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // 3. ENDPOINTS : PIÈCES JOINTES (FileAttachment)
    // ==========================================

    @PostMapping("/{taskId}/attachments")
    public ResponseEntity<FileAttachmentResponseDTO> addAttachment(
            @PathVariable Long taskId,
            @RequestBody FileAttachmentRequestDTO requestDTO) {
        return new ResponseEntity<>(taskService.addAttachment(taskId, requestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{taskId}/attachments")
    public ResponseEntity<List<FileAttachmentResponseDTO>> getAttachmentsByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getAttachmentsByTask(taskId));
    }

    @DeleteMapping("/attachments/{attachmentId}")
    public ResponseEntity<Void> deleteAttachment(@PathVariable Long attachmentId) {
        taskService.deleteAttachment(attachmentId);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // 4. ENDPOINT : HISTORIQUE D'AUDIT (TaskHistory)
    // ==========================================

    @GetMapping("/{taskId}/history")
    public ResponseEntity<List<TaskHistoryResponseDTO>> getTaskHistory(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getTaskHistory(taskId));
    }
    @PostMapping("/ai/generate")
    public ResponseEntity<List<GeneratedTaskProposalDTO>> generateTasksWithAi(
            @RequestBody GenerateTasksRequestDTO requestDTO) {
        return ResponseEntity.ok(taskAiGenerationService.generateTasks(requestDTO));
    }
}
