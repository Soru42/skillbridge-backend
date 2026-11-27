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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillbridge.skillbridge_backend.model.SavedJob;
import com.skillbridge.skillbridge_backend.repository.SavedJobRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/saved-jobs")
public class SavedJobController {

	private final SavedJobRepository savedJobRepository;

	public SavedJobController(SavedJobRepository savedJobRepository) {
		this.savedJobRepository = savedJobRepository;
	}

	// GET /api/saved-jobs : sirf meri jobs
	@GetMapping
	public List<SavedJob> getMyJobs(Authentication authentication) {
		String email = authentication.getName();
		return savedJobRepository.findByUserEmail(email);
	}

	// GET /api/saved-jobs/{id} : meri ek job (kisi aur ki nahi)
	@GetMapping("/{id}")
	public ResponseEntity<?> getMyJob(@PathVariable String id, Authentication authentication) {
		String email = authentication.getName();

		SavedJob job = savedJobRepository.findByIdAndUserEmail(id, email).orElse(null);
		if (job == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Job not found"));
		}
		return ResponseEntity.ok(job);
	}

	// POST /api/saved-jobs : nayi job save karo
	@PostMapping
	public ResponseEntity<SavedJob> createJob(@Valid @RequestBody SavedJob job, Authentication authentication) {

		// Client ki bheji hui id aur email ignore karo
		job.setId(null);
		job.setUserEmail(authentication.getName());

		SavedJob saved = savedJobRepository.save(job);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// DELETE /api/saved-jobs/{id} : sirf apni job delete
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteMyJob(@PathVariable String id, Authentication authentication) {
		String email = authentication.getName();

		SavedJob job = savedJobRepository.findByIdAndUserEmail(id, email).orElse(null);
		if (job == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Job not found"));
		}

		savedJobRepository.delete(job);
		return ResponseEntity.ok(Map.of("message", "Job deleted"));
	}
}