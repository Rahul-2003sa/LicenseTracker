package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Assignment;
import com.example.demo.model.Device;
import com.example.demo.model.License;

public interface AssignmentRepository extends JpaRepository<Assignment,Integer> {
	boolean existsByDeviceAndLicense(Device device, License license);
	 List<Assignment> findByDevice_DeviceId(String deviceId);
	 List<Assignment> findByLicense_LicenseKey(String licenseKey);

	
}
