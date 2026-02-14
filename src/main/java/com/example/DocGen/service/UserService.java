package com.example.DocGen.service;

import com.example.DocGen.model.User;
import com.example.DocGen.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // CREATE
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // READ ALL
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ BY ID
    public User getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    // UPDATE
    public User updateUser(String id, User user) {
        User existing = userRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            existing.setAge(user.getAge());
            return userRepository.save(existing);
        }

        return null;
    }

    // DELETE
    public String deleteUser(String id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
}
