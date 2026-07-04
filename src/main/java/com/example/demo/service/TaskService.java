package com.example.demo.service;

import com.example.demo.domain.Task;

import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    Task getTaskById(Long id);
    List<Task> getAllTasks();
    Task updateTask(Long id, Task taskDetails);
    void deleteTask(Long id);
}
