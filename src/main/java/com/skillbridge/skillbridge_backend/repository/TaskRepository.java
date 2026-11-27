package com.skillbridge.skillbridge_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.skillbridge.skillbridge_backend.model.Task;

public interface TaskRepository extends MongoRepository<Task, String> {

	List<Task> findByUserEmail(String userEmail);

	Optional<Task> findByIdAndUserEmail(String id, String userEmail);
}