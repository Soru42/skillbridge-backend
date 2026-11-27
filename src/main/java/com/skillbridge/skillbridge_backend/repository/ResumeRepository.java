package com.skillbridge.skillbridge_backend.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.skillbridge.skillbridge_backend.model.Resume;

public interface ResumeRepository extends MongoRepository<Resume, String> {

	Optional<Resume> findByUserEmail(String userEmail);
}
