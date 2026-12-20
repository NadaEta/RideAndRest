package com.rideandrest.model;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Driver {
    private final String name;
    private final String car;
    private final double rating;
    @Setter private Location location;
    @Setter private boolean available = true;
    @Setter private double earnings = 0;

    public Driver(String name, String car, double rating, Location location) {
        this.name = name;
        this.car = car;
        this.rating = rating;
        this.location = location;
    }
}
