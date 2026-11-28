package com.collaborapro.projectservice.repository;

import com.collaborapro.projectservice.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    // Récupérer tous les espaces de travail créés par un utilisateur spécifique
    List<Workspace> findByOwnerId(Long ownerId);
}