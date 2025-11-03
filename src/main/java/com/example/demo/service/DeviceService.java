package com.example.demo.service;

import com.example.demo.dto.DevicesResponse;
import com.example.demo.model.Device;
import com.example.demo.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public ResponseEntity<?> addDevice(DevicesResponse request) {
        Optional<Device> isExisting = deviceRepository.findByDeviceId(request.getDeviceId());
        if (isExisting.isPresent()) {
            return ResponseEntity.badRequest().body("Device Already Exists with Device Id: " + request.getDeviceId());
        }

        Device device = new Device();
        device.setDeviceId(request.getDeviceId());
        device.setType(request.getType());
        device.setIpAddress(request.getIpAddress());
        device.setLocation(request.getLocation());
        device.setModel(request.getModel());
        device.setStatus(Device.DeviceStatus.valueOf(request.getStatus().toUpperCase()));

        deviceRepository.save(device);
        return ResponseEntity.ok("Device Added Successfully");
    }

    public ResponseEntity<List<Device>> getAllDevices() {
        return ResponseEntity.ok(deviceRepository.findAll());
    }

    public ResponseEntity<?> getDeviceById(String id) {
        Optional<Device> device = deviceRepository.findByDeviceId(id);
        if (device.isEmpty()) {
            return ResponseEntity.badRequest().body("No device Found With that Id");
        }
        return ResponseEntity.ok(device.get());
    }

    public ResponseEntity<?> updateDevice(String id, DevicesResponse request) {
        Optional<Device> existing = deviceRepository.findByDeviceId(id);
        if (existing.isEmpty()) {
            return ResponseEntity.badRequest().body("No device Found With that Id");
        }

        Device device = existing.get();
        device.setType(request.getType());
        device.setIpAddress(request.getIpAddress());
        device.setLocation(request.getLocation());
        device.setModel(request.getModel());
        device.setStatus(Device.DeviceStatus.valueOf(request.getStatus().toUpperCase()));

        deviceRepository.save(device);
        return ResponseEntity.ok("Device updated Successfully");
    }
}
