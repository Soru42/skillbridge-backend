package com.skillbridge.skillbridge_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.skillbridge.skillbridge_backend.model.SavedJob;

public interface SavedJobRepository extends MongoRepository<SavedJob, String> {

	List<SavedJob> findByUserEmail(String userEmail);

	Optional<SavedJob> findByIdAndUserEmail(String id, String userEmail);
}