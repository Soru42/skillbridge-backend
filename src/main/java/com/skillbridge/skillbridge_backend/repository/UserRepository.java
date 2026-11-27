package com.skillbridge.skillbridge_backend.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.skillbridge.skillbridge_backend.model.User;

public interface UserRepository extends MongoRepository<User, String> {

    // Login ke time email se user dhoondhne ke liye
    Optional<User> findByEmail(String email);

    // Register ke time check karne ke liye: ye email pehle se hai kya?
    boolean existsByEmail(String email);
}