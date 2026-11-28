package com.collaborapro.taskservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "task_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String actionType; // ex: STATUS_CHANGE, ASSIGNEE_CHANGE, CREATION

    private String previousValue;

    private String newValue;

    @Column(nullable = false)
    private Long userId;

    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    @JsonIgnore
    private Task task;

    @PrePersist
    protected void onRecord() {
        this.timestamp = LocalDateTime.now();
    }
}
