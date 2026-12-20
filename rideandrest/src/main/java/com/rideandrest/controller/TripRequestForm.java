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

    @NotNull(message = "Enter a number")
    @DecimalMin(value = "0", message = "Must be at least 0")
    @DecimalMax(value = "20", message = "Must be at most 20")
    private Double destX;

    @NotNull(message = "Enter a number")
    @DecimalMin(value = "0", message = "Must be at least 0")
    @DecimalMax(value = "20", message = "Must be at most 20")
    private Double destY;

    private boolean childSeat;
    private boolean luggage;
    private boolean surge;

    @NotBlank
    private String matching = "nearest";
}