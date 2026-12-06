package com.UberBackend.dto;

import jakarta.validation.constraints.NotBlank;

public class DriverProfileRequestDto {
	@NotBlank private String licenseNumber;
	@NotBlank private String model;
	@NotBlank private String plateNumber;
	@NotBlank private String colour;
	@NotBlank private String vehicleType;
	
	public DriverProfileRequestDto() {
		
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public String getModel() {
		return model;
	}

	public String getPlateNumber() {
		return plateNumber;
	}

	public String getColour() {
		return colour;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	
}
