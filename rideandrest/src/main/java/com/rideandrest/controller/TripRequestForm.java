package com.rideandrest.controller;

import com.rideandrest.model.RideType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TripRequestForm {

    @NotNull(message = "Choose a ride type")
    private RideType type = RideType.ECONOMY;

    @NotNull(message = "Select your pickup location")
    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    private Double pickupLatitude;

    @NotNull(message = "Select your pickup location")
    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    private Double pickupLongitude;

    @NotNull(message = "Select your destination")
    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    private Double destinationLatitude;

    @NotNull(message = "Select your destination")
    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    private Double destinationLongitude;

    private boolean childSeat;
    private boolean luggage;
    private boolean surge;

    @NotBlank
    private String matching = "nearest";
}
