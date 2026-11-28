package com.collaborapro.taskservice.repositories;

import com.collaborapro.taskservice.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Récupérer les commentaires d'une tâche du plus ancien au plus récent
    List<Comment> findByTaskIdOrderByCreatedAtAsc(Long taskId);
}