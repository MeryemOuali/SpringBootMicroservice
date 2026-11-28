package com.collaborapro.taskservice.repositories;

import com.collaborapro.taskservice.entities.TaskHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskHistoryRepository extends JpaRepository<TaskHistory, Long> {
    // Récupérer l'historique d'audit d'une tâche du plus récent au plus ancien
    List<TaskHistory> findByTaskIdOrderByTimestampDesc(Long taskId);
}
