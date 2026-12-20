package com.rideandrest.ride;

public class XLRideFactory extends RideFactory {
    @Override
    public Ride createRide() { return new XLRide(); }
}