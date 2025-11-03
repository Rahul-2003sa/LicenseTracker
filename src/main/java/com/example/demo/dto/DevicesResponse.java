package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DevicesResponse {
	private String deviceId;
	private String type;
	private String ipAddress;
	private String location;
	private String model;
	private String status;
}
