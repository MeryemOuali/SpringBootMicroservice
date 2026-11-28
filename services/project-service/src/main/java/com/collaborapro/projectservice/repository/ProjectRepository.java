package com.collaborapro.projectservice.repository;


import com.collaborapro.projectservice.entity.Project;
import com.collaborapro.projectservice.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByWorkspaceId(Long workspaceId);
    List<Project> findByWorkspaceIdAndStatus(Long workspaceId, ProjectStatus status);
}