package com.skillbridge.skillbridge_backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillbridge.skillbridge_backend.model.Resume;
import com.skillbridge.skillbridge_backend.repository.ResumeRepository;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

	private final ResumeRepository resumeRepository;

	public ResumeController(ResumeRepository resumeRepository) {
		this.resumeRepository = resumeRepository;
	}

	// GET /api/resume : mera resume (nahi bana to khaali object {})
	@GetMapping
	public ResponseEntity<Map<String, Object>> getMyResume(Authentication authentication) {

		Resume resume = resumeRepository.findByUserEmail(authentication.getName()).orElse(null);

		if (resume == null || resume.getData() == null) {
			return ResponseEntity.ok(new HashMap<>());
		}
		return ResponseEntity.ok(resume.getData());
	}

	// PUT /api/resume : resume save karo (pehli baar bane to create, warna update)
	@PutMapping
	public ResponseEntity<Map<String, Object>> saveMyResume(@RequestBody Map<String, Object> data,
			Authentication authentication) {

		String email = authentication.getName();

		// Purana resume mila to wahi use karo, nahi to naya banao
		Resume resume = resumeRepository.findByUserEmail(email).orElse(new Resume());

		resume.setUserEmail(email);
		resume.setData(data);
		resumeRepository.save(resume);

		return ResponseEntity.ok(resume.getData());
	}
}