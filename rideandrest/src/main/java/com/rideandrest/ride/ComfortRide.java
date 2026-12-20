package com.rideandrest.ride;

public class ComfortRide implements Ride {

    @Override
    public String description() {
        return "Comfort Ride";
    }

    @Override
    public double fare(double km) {
        return 150 + (km * 45);
    }
}