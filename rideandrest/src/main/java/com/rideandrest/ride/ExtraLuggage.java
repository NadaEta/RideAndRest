package com.rideandrest.ride;
//decortaor pattern
public class ExtraLuggage extends RideDecorator {
    public ExtraLuggage(Ride ride) { super(ride); }
    public String description() { return ride.description() + " + Extra luggage"; }
    public double fare(double km) { return ride.fare(km) + 3.00; }
}