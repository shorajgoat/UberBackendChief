package com.UberBackend.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;

public class RideRequestDto {
@DecimalMin(value="-90.0") @DecimalMax(value="90.0")
private double pickupLatitude;
@DecimalMin(value="-180.0") @DecimalMax(value="180.0")
private double pickupLongitude;
@DecimalMin(value="-90.0") @DecimalMax(value="90.0")
private double dropLatitude;
@DecimalMin(value="-180.0") @DecimalMax(value="180.0")
private double dropLongitude;
@NotBlank
private String pickUpAdress;
@NotBlank
private String dropAdress;


public RideRequestDto() {
	
}


public RideRequestDto(double pickupLatitude, double pickupLongitude, double dropLatitude, double dropLongitude,
		String pickUpAdress, String dropAdress) {
	this.pickupLatitude = pickupLatitude;
	this.pickupLongitude = pickupLongitude;
	this.dropLatitude = dropLatitude;
	this.dropLongitude = dropLongitude;
	this.pickUpAdress = pickUpAdress;
	this.dropAdress = dropAdress;
}


public double getPickupLatitude() {
	return pickupLatitude;
}


public void setPickupLatitude(double pickupLatitude) {
	this.pickupLatitude = pickupLatitude;
}


public double getPickupLongitude() {
	return pickupLongitude;
}


public void setPickupLongitude(double pickupLongitude) {
	this.pickupLongitude = pickupLongitude;
}


public double getDropLatitude() {
	return dropLatitude;
}


public void setDropLatitude(double dropLatitude) {
	this.dropLatitude = dropLatitude;
}


public double getDropLongitude() {
	return dropLongitude;
}


public void setDropLongitude(double dropLongitude) {
	this.dropLongitude = dropLongitude;
}


@JsonProperty("pickupAddress")
public String getPickUpAdress() {
	return pickUpAdress;
}


@JsonProperty("pickupAddress")
@JsonAlias("pickUpAdress")
public void setPickUpAdress(String pickUpAdress) {
	this.pickUpAdress = pickUpAdress;
}


@JsonProperty("dropoffAddress")
@JsonAlias({"dropAdress", "dropAddress"})
public String getDropAdress() {
	return dropAdress;
}


@JsonProperty("dropoffAddress")
@JsonAlias({"dropAdress", "dropAddress"})
public void setDropAdress(String dropAdress) {
	this.dropAdress = dropAdress;
}




}
