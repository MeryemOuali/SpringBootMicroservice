package com.collaborapro.taskservice.repositories;

import com.collaborapro.taskservice.enums.Priority;
import com.collaborapro.taskservice.entities.Task;
import com.collaborapro.taskservice.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Lister toutes les tâches d'un projet spécifique
    List<Task> findByProjectId(Long projectId);

    // Lister les tâches assignées à un utilisateur
    List<Task> findByAssigneeId(Long assigneeId);

    // Filtrer les tâches d'un projet par statut (ex: tableau Kanban)
    List<Task> findByProjectIdAndStatus(Long projectId, TaskStatus status);

    // Filtrer les tâches d'un projet par priorité
    List<Task> findByProjectIdAndPriority(Long projectId, Priority priority);
}