package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonCreator;

@Entity
@Table(name = "license")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class License {

    @Id
    @Column(name = "license_key", length = 50)
    private String licenseKey; // Unique alphanumeric key

    @Column(name = "software_name", nullable = false, length = 100)
    private String softwareName; // e.g., SolarWinds NMS

    @ManyToOne
    @JoinColumn(
        name = "vendor_id",
        foreignKey = @ForeignKey(name = "fk_license_vendor"),
        referencedColumnName = "vendor_id"
    )
    private Vendor vendor; // optional, can be null

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_to", nullable = false)
    private LocalDate validTo;

    @Enumerated(EnumType.STRING)
    @Column(name = "license_type", nullable = false, length = 20)
    private LicenseType licenseType;

    @Column(name = "max_usage", nullable = false)
    private Integer maxUsage = 0;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    // Enum for license type
    public enum LicenseType {
        PER_DEVICE("Per Device"),
        PER_USER("Per User"),
        ENTERPRISE("Enterprise");

        private final String label;

        LicenseType(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
        @JsonCreator
        public static LicenseType fromLabel(String label) {
            for (LicenseType type : LicenseType.values()) {
                if (type.label.equalsIgnoreCase(label)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown license type: " + label);
    }
    }
}
