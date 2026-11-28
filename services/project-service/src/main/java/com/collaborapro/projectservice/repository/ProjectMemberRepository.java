package com.collaborapro.projectservice.repository;

import com.collaborapro.projectservice.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {
    // Lister tous les membres d'un projet
    List<ProjectMember> findByProjectId(Long projectId);

    // Lister tous les projets auxquels un utilisateur participe
    List<ProjectMember> findByUserId(Long userId);

    // Vérifier si un utilisateur est déjà membre d'un projet (éviter les doublons)
    boolean existsByProjectIdAndUserId(Long projectId, Long userId);

    // Récupérer un membre spécifique dans un projet
    Optional<ProjectMember> findByProjectIdAndUserId(Long projectId, Long userId);
}