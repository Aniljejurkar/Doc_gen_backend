package com.example.DocGen.repository;

import com.example.DocGen.model.User;   // ✅ CORRECT
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}
