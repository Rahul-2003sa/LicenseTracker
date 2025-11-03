package com.example.demo.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String email;
    private String name;
    private String password; // NOT passwordHash
    private String role;     // ADMIN, ENGINEER, AUDITOR
}
