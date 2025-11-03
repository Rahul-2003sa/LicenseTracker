package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AssignmentResponse;
import com.example.demo.model.Assignment;
import com.example.demo.model.Device;
import com.example.demo.model.License;
import com.example.demo.repository.AssignmentRepository;
import com.example.demo.repository.DeviceRepository;
import com.example.demo.repository.LicenseRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/Admin/Assignment")
@CrossOrigin
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentRepository assignmentRepository;
    private final DeviceRepository deviceRepository;
    private final LicenseRepository licenseRepository;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/Assign")
    public ResponseEntity<?> assignDevice(@RequestBody AssignmentResponse request) {
        Device device = deviceRepository.findById(request.getDeviceId())
                .orElseThrow(() -> new RuntimeException("Device Not Found"));
        License license = licenseRepository.findById(request.getLicenseKey())
                .orElseThrow(() -> new RuntimeException("License key not found"));
        if (assignmentRepository.existsByDeviceAndLicense(device, license)) {
            return ResponseEntity.badRequest().body("Already Assigned");
        }
        Assignment assign = new Assignment();
        assign.setDevice(device);
        assign.setLicense(license);
        assign.setDate(request.getDate());
        assignmentRepository.save(assign);
        return ResponseEntity.ok("Device Assigned Successfully");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/devices/{deviceid}")
    public ResponseEntity<List<Assignment>> getDeviceAssignments(@PathVariable String deviceid) {
        return ResponseEntity.ok(assignmentRepository.findByDevice_DeviceId(deviceid));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/license/{licenseKey}")
    public ResponseEntity<List<Assignment>> getLicenseAssignments(@PathVariable String licenseKey) {
        return ResponseEntity.ok(assignmentRepository.findByLicense_LicenseKey(licenseKey));
    }
}
