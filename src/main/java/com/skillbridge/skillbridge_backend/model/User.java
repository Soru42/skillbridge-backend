package com.skillbridge.skillbridge_backend.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Ye class MongoDB ke "users" collection ka ek document hai
@Document(collection = "users")
public class User {

    // MongoDB apne aap unique id deta hai
    @Id
    private String id;

    private String name;

    // Email se login hoga, isliye hum ise unique rakhenge (check AuthController mein karenge)
    private String email;

    // Yahan BCrypt hash save hoga, asli password nahi
    private String password;

    private LocalDateTime createdAt;

    // Khali constructor (Spring ko chahiye)
    public User() {
    }

    // Naya user banane ke liye constructor
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}