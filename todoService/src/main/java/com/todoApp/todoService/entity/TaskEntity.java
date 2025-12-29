package com.todoApp.todoService.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "task")
public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "user_id")
    private Long userId;

    @OneToOne(cascade = CascadeType.ALL , orphanRemoval = true)  // "orphanRemoval = true" to delete old details from database in update case
    @JoinColumn(name = "task_details_id")
    private TaskDetailsEntity taskDetails;

}
