package com.collaborapro.projectservice.controller;

import com.collaborapro.projectservice.entity.Project;
import com.collaborapro.projectservice.entity.Workspace;
import com.collaborapro.projectservice.services.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

    private final ProjectService projectService;

    // ==========================================
    // ENDPOINTS : WORKSPACES
    // ==========================================

    @PostMapping
    public ResponseEntity<Workspace> createWorkspace(@RequestBody Workspace workspace) {
        return new ResponseEntity<>(projectService.createWorkspace(workspace), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Workspace>> getAllWorkspaces() {
        return ResponseEntity.ok(projectService.getAllWorkspaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workspace> getWorkspaceById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getWorkspaceById(id));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Workspace>> getWorkspacesByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(projectService.getWorkspacesByOwner(ownerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Workspace> updateWorkspace(
            @PathVariable Long id,
            @RequestBody Workspace workspaceDetails) {
        return ResponseEntity.ok(projectService.updateWorkspace(id, workspaceDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkspace(@PathVariable Long id) {
        projectService.deleteWorkspace(id);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // ENDPOINTS : PROJETS D'UN WORKSPACE
    // ==========================================

    @PostMapping("/{workspaceId}/projects")
    public ResponseEntity<Project> createProject(
            @PathVariable Long workspaceId,
            @RequestBody Project project) {
        return new ResponseEntity<>(projectService.createProject(workspaceId, project), HttpStatus.CREATED);
    }

    @GetMapping("/{workspaceId}/projects")
    public ResponseEntity<List<Project>> getProjectsByWorkspace(@PathVariable Long workspaceId) {
        return ResponseEntity.ok(projectService.getProjectsByWorkspace(workspaceId));
    }
}