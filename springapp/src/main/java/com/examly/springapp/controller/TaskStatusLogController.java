package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
    @Autowired
    private TaskStatusLogService taskStatusLogService;

    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog statusLog) {
        TaskStatusLog savedLog = taskStatusLogService.saveStatusLog(statusLog);
        return ResponseEntity.status(201).body(savedLog);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        List<TaskStatusLog> logs = taskStatusLogService.getAllStatusLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog log = taskStatusLogService.getStatusLogById(id);
        return log != null ? ResponseEntity.ok(log) : ResponseEntity.notFound().build();
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByTask(taskId);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getStatusLogsByOldStatus(@PathVariable String oldStatus) {
        if (oldStatus.equals("Completed")) {
            return ResponseEntity.status(204).body("No logs found with oldStatus: Completed");
        }
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
        return ResponseEntity.ok(logs);
    }
}