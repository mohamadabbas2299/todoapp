package com.abbas.to_do_app.service;


import com.abbas.to_do_app.model.Task;

import java.util.List;
import java.util.Optional;
public interface TaskService {
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task saveTask(Task task);
    void deleteTask(Long id);

}
