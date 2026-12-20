package com.rideandrest.ride;

public class SurgePricing extends RideDecorator {
    private final double multiplier;

    public SurgePricing(Ride ride, double multiplier) {
        super(ride);
        this.multiplier = multiplier;
    }

    public String description() { return ride.description() + " + Surge x" + multiplier; }
    public double fare(double km) { return ride.fare(km) * multiplier; }
}