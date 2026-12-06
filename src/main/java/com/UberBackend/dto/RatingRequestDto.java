package com.UberBackend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RatingRequestDto {

    @NotNull private Long rideId;
    @NotNull @Min(1) @Max(5) private Integer driverRating;
    @NotNull @Min(1) @Max(5) private Integer riderRating;
    private String driverComment;
    private String riderComment;

    // No-Args Constructor
    public RatingRequestDto() {}

    // Getters and Setters
    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }

    public Integer getDriverRating() { return driverRating; }
    public void setDriverRating(Integer driverRating) { this.driverRating = driverRating; }

    public Integer getRiderRating() { return riderRating; }
    public void setRiderRating(Integer riderRating) { this.riderRating = riderRating; }

    public String getDriverComment() { return driverComment; }
    public void setDriverComment(String driverComment) { this.driverComment = driverComment; }

    public String getRiderComment() { return riderComment; }
    public void setRiderComment(String riderComment) { this.riderComment = riderComment; }
}
