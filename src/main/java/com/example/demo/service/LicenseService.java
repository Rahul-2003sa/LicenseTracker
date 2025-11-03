package com.example.demo.service;

import com.example.demo.dto.LicenseResponse;
import com.example.demo.model.License;
import com.example.demo.model.Vendor;
import com.example.demo.repository.LicenseRepository;
import com.example.demo.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LicenseService {

    private final LicenseRepository licenseRepository;
    private final VendorRepository vendorRepository;

    public ResponseEntity<?> addLicense(LicenseResponse request) {
        Optional<License> existing = licenseRepository.findById(request.getLicenseKey());
        if (existing.isPresent()) {
            return ResponseEntity.badRequest().body("License Already Exists....");
        }

        Vendor vendor = null;
        if (request.getVendorId() != null) {
            vendor = vendorRepository.findById(request.getVendorId()).orElse(null);
        }

        License.LicenseType type;
        try {
            type = License.LicenseType.valueOf(request.getLicenseType());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid license type: " + request.getLicenseType());
        }

        License license = new License();
        license.setLicenseKey(request.getLicenseKey());
        license.setSoftwareName(request.getSoftwareName());
        license.setVendor(vendor);
        license.setValidFrom(request.getValidFrom());
        license.setValidTo(request.getValidTo());
        license.setLicenseType(type);
        license.setMaxUsage(request.getMaxUsage());
        license.setNotes(request.getNotes());

        licenseRepository.save(license);
        return ResponseEntity.ok(license);
    }

    public ResponseEntity<?> updateLicense(String id, LicenseResponse request) {
        Optional<License> existing = licenseRepository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.badRequest().body("No License found with ID: " + id);
        }

        Vendor vendor = null;
        if (request.getVendorId() != null) {
            vendor = vendorRepository.findById(request.getVendorId()).orElse(null);
        }

        License.LicenseType type;
        try {
            type = License.LicenseType.valueOf(request.getLicenseType());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid license type: " + request.getLicenseType());
        }

        License license = existing.get();
        license.setSoftwareName(request.getSoftwareName());
        license.setVendor(vendor);
        license.setValidFrom(request.getValidFrom());
        license.setValidTo(request.getValidTo());
        license.setLicenseType(type);
        license.setMaxUsage(request.getMaxUsage());
        license.setNotes(request.getNotes());

        licenseRepository.save(license);
        return ResponseEntity.ok("License updated successfully!");
    }

    public ResponseEntity<List<License>> getAllLicenses() {
        return ResponseEntity.ok(licenseRepository.findAll());
    }

    public ResponseEntity<?> getLicenseById(String id) {
        Optional<License> license = licenseRepository.findById(id);
        if (license.isEmpty()) {
            return ResponseEntity.badRequest().body("No License Found With that Id");
        }
        return ResponseEntity.ok(license.get());
    }
}
