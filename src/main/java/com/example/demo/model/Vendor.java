package com.example.demo.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "vendor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vendor_id")
    private Integer vendorId; // Primary key

    @Column(name = "vendor_name", nullable = false, length = 100)
    private String vendorName;

    @Column(name = "support_email", length = 100)
    private String supportEmail;

}

