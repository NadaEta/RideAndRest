package com.rideandrest.ride;

public class ComfortRideFactory extends RideFactory {
    @Override
    public Ride createRide() { return new ComfortRide(); }
}