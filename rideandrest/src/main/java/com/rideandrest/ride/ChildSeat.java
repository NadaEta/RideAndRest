package com.rideandrest.ride;
//decorator pattern
public class ChildSeat extends RideDecorator {
    public ChildSeat(Ride ride) { super(ride); }
    public String description() { return ride.description() + " + Child seat"; }
    public double fare(double km) { return ride.fare(km) + 2.50; }
}