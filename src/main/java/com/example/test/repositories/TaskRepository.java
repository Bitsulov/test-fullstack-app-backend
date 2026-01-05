package com.example.test.repositories;

import com.example.test.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import com.example.test.models.entities.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByIdGreaterThanOrderByIdAsc(Long cursor, Pageable pageable);
    List<Task> findByUserOrderByIdDesc(User user);
}
