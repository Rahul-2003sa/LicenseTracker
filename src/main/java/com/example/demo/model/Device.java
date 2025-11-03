package com.example.demo.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "device")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {

    @Id
    @Column(name = "device_id", length = 30)
    private String deviceId; // e.g., RTR-BLR-001

    @Column(name = "type", nullable = false, length = 30)
    private String type; // Router, Switch, etc.

    @Column(name = "ip_address", nullable = false, unique = true, length = 15)
    private String ipAddress;

    @Column(name = "location", length = 100)
    private String location; // Region, site, or Data Center

    @Column(name = "model", length = 50)
    private String model; // Vendor-specific model

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private DeviceStatus status = DeviceStatus.ACTIVE;

   

    // Enum for device status
    public enum DeviceStatus {
        ACTIVE,
        OBSOLETE,
        MAINTENANCE,
        DECOMMISSIONED
    }
}
