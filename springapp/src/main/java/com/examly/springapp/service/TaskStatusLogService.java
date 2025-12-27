package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

public interface TaskStatusLogService {
    List<TaskStatusLog> getAllStatusLogs();
    TaskStatusLog getStatusLogById(Long id);
    TaskStatusLog saveStatusLog(TaskStatusLog statusLog);
    List<TaskStatusLog> getLogsByTask(Long taskId);
    List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}