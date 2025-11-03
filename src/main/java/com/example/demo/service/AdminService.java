package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.Userrepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final Userrepository userRepository;

    // ✅ Get all engineers
    public ResponseEntity<List<User>> getAllEngineers() {
        List<User> engineers = userRepository.findByRole(User.Role.ENGINEER);
        return ResponseEntity.ok(engineers);
    }

    // ✅ Get all auditors
    public ResponseEntity<List<User>> getAllAuditors() {
        List<User> auditors = userRepository.findByRole(User.Role.AUDITOR);
        return ResponseEntity.ok(auditors);
    }

    // ✅ Delete engineer
    public String deleteEngineer(Integer userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Engineer not found with ID: " + userId));

        if (user.getRole() != User.Role.ENGINEER) {
            throw new RuntimeException("User is not an engineer!");
        }

        userRepository.delete(user);
        return "Engineer deleted successfully!";
    }


    // ✅ Delete auditor
    public ResponseEntity<?> deleteAuditor(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty() || user.get().getRole() != User.Role.AUDITOR) {
            return ResponseEntity.badRequest().body("Auditor not found with ID: " + userId);
        }
        userRepository.delete(user.get());
        return ResponseEntity.ok("Auditor deleted successfully!");
    }
}
