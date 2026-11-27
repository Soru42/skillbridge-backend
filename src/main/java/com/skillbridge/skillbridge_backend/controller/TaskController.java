package com.skillbridge.skillbridge_backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillbridge.skillbridge_backend.model.Task;
import com.skillbridge.skillbridge_backend.repository.TaskRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskRepository taskRepository;

	public TaskController(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	// GET /api/tasks : meri saari tasks
	@GetMapping
	public List<Task> getMyTasks(Authentication authentication) {
		return taskRepository.findByUserEmail(authentication.getName());
	}

	// POST /api/tasks : nayi task banao
	@PostMapping
	public ResponseEntity<Task> createTask(@Valid @RequestBody Task task, Authentication authentication) {

		// Client ki id aur email ignore, server khud set karta hai
		task.setId(null);
		task.setUserEmail(authentication.getName());

		Task saved = taskRepository.save(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// PUT /api/tasks/{id} : apni task edit karo (title, skill, completed)
	@PutMapping("/{id}")
	public ResponseEntity<?> updateTask(@PathVariable String id, @Valid @RequestBody Task newData,
			Authentication authentication) {

		Task task = taskRepository.findByIdAndUserEmail(id, authentication.getName()).orElse(null);
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Task not found"));
		}

		// Sirf ye fields badalne dete hain; id aur userEmail wahi rehte hain
		task.setTitle(newData.getTitle());
		task.setSkill(newData.getSkill());
		task.setCompleted(newData.isCompleted());

		return ResponseEntity.ok(taskRepository.save(task));
	}

	// DELETE /api/tasks/{id} : apni task delete karo
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteTask(@PathVariable String id, Authentication authentication) {

		Task task = taskRepository.findByIdAndUserEmail(id, authentication.getName()).orElse(null);
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Task not found"));
		}

		taskRepository.delete(task);
		return ResponseEntity.ok(Map.of("message", "Task deleted"));
	}
}