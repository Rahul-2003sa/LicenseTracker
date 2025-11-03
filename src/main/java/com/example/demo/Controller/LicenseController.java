package com.example.demo.Controller;

import com.example.demo.dto.LicenseResponse;
import com.example.demo.model.License;
import com.example.demo.service.LicenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class LicenseController {

    private final LicenseService licenseService;

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER')")
    @PostMapping("/licenses/Addlicense")
    public ResponseEntity<?> addLicense(@RequestBody LicenseResponse request) {
        return licenseService.addLicense(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/licenses/update/{Id}")
    public ResponseEntity<?> updateLicense(@PathVariable String Id, @RequestBody LicenseResponse request) {
        return licenseService.updateLicense(Id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER','AUDITOR')")
    @GetMapping("/licenses/AllLicenses")
    public ResponseEntity<List<License>> getAllLicenses() {
        return licenseService.getAllLicenses();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER','AUDITOR')")
    @GetMapping("/licenses/{Id}")
    public ResponseEntity<?> getLicenseById(@PathVariable String Id) {
        return licenseService.getLicenseById(Id);
    }
}
