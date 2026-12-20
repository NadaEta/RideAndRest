package com.rideandrest.ride;
//ECONOMY RIDE FACTORY
public class EconomyRideFactory extends RideFactory {
    @Override 
    public Ride createRide() {
        return new EconomyRide();
    }
}