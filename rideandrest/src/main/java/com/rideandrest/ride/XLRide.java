package com.rideandrest.ride;

public class XLRide implements Ride {

    @Override
    public String description() {
        return "XL Ride";
    }

    @Override
    public double fare(double km) {
        return 200 + (km * 60);
    }
}