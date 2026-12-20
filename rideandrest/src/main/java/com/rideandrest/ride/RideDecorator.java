package com.rideandrest.ride;

public abstract class RideDecorator implements Ride {
    protected final Ride ride;

    protected RideDecorator(Ride ride) { this.ride = ride; }
}