package com.rideandrest.ride;

public class EconomyRide implements Ride {

    @Override
    public String description() {
        return "Economy Ride";
    }

    @Override
    public double fare(double km) {
        return 100 + (km * 30);
    }
}