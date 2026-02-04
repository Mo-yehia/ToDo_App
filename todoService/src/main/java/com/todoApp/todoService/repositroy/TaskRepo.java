package com.todoApp.todoService.repositroy;

import com.todoApp.todoService.entity.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepo extends JpaRepository<TaskEntity,Long> {
    Page<TaskEntity> findAll(Pageable pageable);
    Optional<TaskEntity> findByTitle(String title);
    Page<TaskEntity> findByUserId(Long userId, Pageable pageable);

}
