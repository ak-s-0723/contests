package org.example.contest.repos;

import org.example.contest.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);
}
