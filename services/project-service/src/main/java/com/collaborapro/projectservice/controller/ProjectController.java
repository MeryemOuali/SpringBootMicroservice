package com.collaborapro.projectservice.controller;

import com.collaborapro.projectservice.entity.Project;
import com.collaborapro.projectservice.entity.ProjectMember;
import com.collaborapro.projectservice.enums.ProjectStatus;
import com.collaborapro.projectservice.services.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // ==========================================
    // ENDPOINTS : PROJETS (Opérations directes)
    // ==========================================

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long projectId,
            @RequestBody Project projectDetails) {
        return ResponseEntity.ok(projectService.updateProject(projectId, projectDetails));
    }

    @PatchMapping("/{projectId}/status")
    public ResponseEntity<Project> updateProjectStatus(
            @PathVariable Long projectId,
            @RequestParam ProjectStatus status) {
        return ResponseEntity.ok(projectService.updateProjectStatus(projectId, status));
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // ENDPOINTS : MEMBRES DU PROJET
    // ==========================================

    @PostMapping("/{projectId}/members")
    public ResponseEntity<ProjectMember> addMemberToProject(
            @PathVariable Long projectId,
            @RequestBody ProjectMember member) {
        return new ResponseEntity<>(projectService.addMemberToProject(projectId, member), HttpStatus.CREATED);
    }

    @GetMapping("/{projectId}/members")
    public ResponseEntity<List<ProjectMember>> getProjectMembers(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProjectMembers(projectId));
    }

    @PatchMapping("/{projectId}/members/{userId}")
    public ResponseEntity<ProjectMember> updateMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long userId,
            @RequestParam String role) {
        return ResponseEntity.ok(projectService.updateMemberRole(projectId, userId, role));
    }

    @DeleteMapping("/{projectId}/members/{userId}")
    public ResponseEntity<Void> removeMemberFromProject(
            @PathVariable Long projectId,
            @PathVariable Long userId) {
        projectService.removeMemberFromProject(projectId, userId);
        return ResponseEntity.noContent().build();
    }
}
