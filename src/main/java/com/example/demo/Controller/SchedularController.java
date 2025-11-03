package com.example.demo.Controller;

import com.example.demo.model.License;
import com.example.demo.repository.LicenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@EnableScheduling
public class SchedularController {

    private final LicenseRepository licenseRepository;

    // Store alerts in-memory for demo purposes
    private List<License> expiringLicenses;

    /**
     * Daily scheduler that checks for licenses expiring within 30 days.
     * Runs every day at midnight (00:00)
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void checkExpiringLicenses() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(30);

        expiringLicenses = licenseRepository.findAll().stream()
                .filter(license -> license.getValidTo() != null &&
                        !license.getValidTo().isBefore(today) &&
                        license.getValidTo().isBefore(threshold))
                .collect(Collectors.toList());

        System.out.println("✅ Scheduler ran: Found " + expiringLicenses.size() + " expiring licenses.");
    }

    /**
     * API endpoint to fetch alerts (licenses close to expiry)
     * Example: /api/alerts?days=30
     */
    @GetMapping("/alerts")
    public ResponseEntity<List<License>> getAlerts(@RequestParam(defaultValue = "30") int days) {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(days);

        List<License> result = licenseRepository.findAll().stream()
                .filter(license -> license.getValidTo() != null &&
                        !license.getValidTo().isBefore(today) &&
                        license.getValidTo().isBefore(threshold))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * Optional: View last auto-generated alerts (from daily job)
     */
    @GetMapping("/alerts/latest")
    public ResponseEntity<List<License>> getLatestAlerts() {
        return ResponseEntity.ok(expiringLicenses != null ? expiringLicenses : List.of());
    }
}
