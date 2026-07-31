package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController // Says "I'm a REST API controller!"
@RequestMapping("/api/tasks") // Base URL all methods
 public class TaskController {

    // Our "database" (hardcoded list)
    private List<Task> tasks =Arrays.aslist(
        new Task(1L, "Learn spring Boot","Watch tutorials" and code along", false),
        new Task(3L, "Deploy to Cloud", "Put it on the internet", true)
        );

        // GET /api/tasks - Get all tasks
        @GetMapping
        public List<Task> getAllTasks() {
             return tasks; // Automatically converts to JSON!
             }

             //GET /api/tasks/1 - Get one task by ID
             @GetMapping("/{id}")
             public Task getTaskbyId@PathVariable Long id) {
               for (Task task : tasks) {
                 if (task.getId().equals(id)) {
                   return task;
                 }
 }
                 return null; // TODO: Handle "not found" properly
              }
 }      
              
