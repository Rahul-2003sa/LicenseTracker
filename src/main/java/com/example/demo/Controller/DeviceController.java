package com.example.demo.Controller;

import com.example.demo.dto.DevicesResponse;
import com.example.demo.model.Device;
import com.example.demo.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER')")
    @PostMapping("/devices/AddDevices")
    public ResponseEntity<?> addDevice(@RequestBody DevicesResponse request) {
        return deviceService.addDevice(request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER','AUDITOR')")
    @GetMapping("/devices/AllDevices")
    public ResponseEntity<List<Device>> getAllDevices() {
        return deviceService.getAllDevices();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ENGINEER','AUDITOR')")
    @GetMapping("/devices/{Id}")
    public ResponseEntity<?> getDeviceById(@PathVariable String Id) {
        return deviceService.getDeviceById(Id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/device/update/{Id}")
    public ResponseEntity<?> updateDevice(@PathVariable String Id, @RequestBody DevicesResponse request) {
        return deviceService.updateDevice(Id, request);
    }
}
