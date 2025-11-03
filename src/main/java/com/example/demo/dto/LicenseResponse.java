package com.example.demo.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LicenseResponse {
	private String licenseKey;
	private String softwareName;
	private Integer vendorId;
	private String vendorName;
	private LocalDate validFrom;
	private LocalDate validTo;
	private String licenseType;    // Enum as string
	private Integer maxUsage;
	private String notes;
	
}
