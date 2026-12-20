package com.rideandrest.model;

public class AcceptedState extends AbstractTripState {
    public void driverArrived(Trip trip) { trip.setState(new DriverArrivedState()); }
    public TripStatus getStatus() { return TripStatus.ACCEPTED; }
}