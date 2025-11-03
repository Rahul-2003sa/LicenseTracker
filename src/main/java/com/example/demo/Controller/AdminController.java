package com.example.demo.Controller;

import com.example.demo.model.User;
import com.example.demo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // ✅ Get All Engineers
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/AllEngineer")
    public ResponseEntity<List<User>> allEngineers() {
        return adminService.getAllEngineers();
    }

    // ✅ Get All Auditors
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/AllAuditors")
    public ResponseEntity<List<User>> allAuditors() {
        return adminService.getAllAuditors();
    }

    // ✅ Delete Engineer
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteEngineer/{userId}")
    public String deleteEngineer(@PathVariable Integer userId) {
        return adminService.deleteEngineer(userId);
    }

    // ✅ Delete Auditor
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteAuditor/{userId}")
    public ResponseEntity<?> deleteAuditor(@PathVariable Integer userId) {
        return adminService.deleteAuditor(userId);
    }
}
