package com.example.demo.service.impl;

import com.example.demo.domain.Task;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    // Constructor Injection (Preferred over @Autowired)
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional // Ensures database consistency
    public Task createTask(Task task) {
        log.info("[TaskServiceImpl] Creating Task");
        return taskRepository.save(task);
    }

    @Override
    @Transactional(readOnly = true) // Optimizes performance for read-only queries
    public Task getTaskById(Long id) {
        log.info("[TaskServiceImpl] Get Task with id: {}", id);
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        log.info("[TaskServiceImpl] Get all Tasks");
        return taskRepository.findAll();
    }

    @Override
    @Transactional
    public Task updateTask(Long id, Task taskDetails) {
        log.info("[TaskServiceImpl] Update Task with id: {}", id);

        // 1. Find existing task
        Task existingTask = getTaskById(id);

        // 2. Update fields
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setCompleted(taskDetails.isCompleted());

        // 3. Save (Because of @Transactional, JPA actually auto-saves dirty entities, but explicitly saving is clearer)
        return taskRepository.save(existingTask);
    }

    @Override
    @Transactional
    public void deleteTask(Long id) {
        log.info("[TaskServiceImpl] Delete Task with id: {}", id);
        Task existingTask = getTaskById(id);
        taskRepository.delete(existingTask);
    }
}
