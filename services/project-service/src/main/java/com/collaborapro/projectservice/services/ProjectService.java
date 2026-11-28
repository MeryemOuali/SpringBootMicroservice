package com.collaborapro.projectservice.services;

import com.collaborapro.projectservice.entity.Project;
import com.collaborapro.projectservice.entity.ProjectMember;
import com.collaborapro.projectservice.enums.ProjectStatus;
import com.collaborapro.projectservice.entity.Workspace;
import com.collaborapro.projectservice.exceptions.ResourceNotFoundException;
import com.collaborapro.projectservice.repository.ProjectMemberRepository;
import com.collaborapro.projectservice.repository.ProjectRepository;
import com.collaborapro.projectservice.repository.WorkspaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final WorkspaceRepository workspaceRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;

    // ==========================================
    // 1. GESTION DES WORKSPACES
    // ==========================================

    public Workspace createWorkspace(Workspace workspace) {
        return workspaceRepository.save(workspace);
    }

    @Transactional(readOnly = true)
    public List<Workspace> getAllWorkspaces() {
        return workspaceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Workspace getWorkspaceById(Long id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workspace introuvable avec l'ID : " + id));
    }

    @Transactional(readOnly = true)
    public List<Workspace> getWorkspacesByOwner(Long ownerId) {
        return workspaceRepository.findByOwnerId(ownerId);
    }

    public Workspace updateWorkspace(Long id, Workspace workspaceDetails) {
        Workspace existing = getWorkspaceById(id);
        existing.setName(workspaceDetails.getName());
        existing.setDescription(workspaceDetails.getDescription());
        return workspaceRepository.save(existing);
    }

    public void deleteWorkspace(Long id) {
        Workspace existing = getWorkspaceById(id);
        workspaceRepository.delete(existing);
    }

    // ==========================================
    // 2. GESTION DES PROJETS
    // ==========================================

    public Project createProject(Long workspaceId, Project project) {
        Workspace workspace = getWorkspaceById(workspaceId);
        project.setWorkspace(workspace);
        if (project.getStatus() == null) {
            project.setStatus(ProjectStatus.PENDING);
        }
        return projectRepository.save(project);
    }

    @Transactional(readOnly = true)
    public List<Project> getProjectsByWorkspace(Long workspaceId) {
        // Vérifie d'abord que le workspace existe
        getWorkspaceById(workspaceId);
        return projectRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Projet introuvable avec l'ID : " + projectId));
    }

    public Project updateProject(Long projectId, Project projectDetails) {
        Project existing = getProjectById(projectId);
        existing.setName(projectDetails.getName());
        existing.setDescription(projectDetails.getDescription());
        existing.setStartDate(projectDetails.getStartDate());
        existing.setEndDate(projectDetails.getEndDate());
        if (projectDetails.getStatus() != null) {
            existing.setStatus(projectDetails.getStatus());
        }
        return projectRepository.save(existing);
    }

    public Project updateProjectStatus(Long projectId, ProjectStatus status) {
        Project existing = getProjectById(projectId);
        existing.setStatus(status);
        return projectRepository.save(existing);
    }

    public void deleteProject(Long projectId) {
        Project existing = getProjectById(projectId);
        projectRepository.delete(existing);
    }

    // ==========================================
    // 3. GESTION DES MEMBRES DU PROJET
    // ==========================================

    public ProjectMember addMemberToProject(Long projectId, ProjectMember member) {
        Project project = getProjectById(projectId);

        if (projectMemberRepository.existsByProjectIdAndUserId(projectId, member.getUserId())) {
            throw new IllegalArgumentException("L'utilisateur avec l'ID " + member.getUserId() + " est déjà membre de ce projet.");
        }

        member.setProject(project);
        return projectMemberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<ProjectMember> getProjectMembers(Long projectId) {
        getProjectById(projectId);
        return projectMemberRepository.findByProjectId(projectId);
    }

    public ProjectMember updateMemberRole(Long projectId, Long userId, String newRole) {
        ProjectMember member = projectMemberRepository.findByProjectIdAndUserId(projectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable dans ce projet."));
        member.setProjectRole(newRole);
        return projectMemberRepository.save(member);
    }

    public void removeMemberFromProject(Long projectId, Long userId) {
        ProjectMember member = projectMemberRepository.findByProjectIdAndUserId(projectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable dans ce projet."));
        projectMemberRepository.delete(member);
    }
}
