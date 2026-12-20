package com.rideandrest.model;

public class DriverArrivedState extends AbstractTripState {
    public void start(Trip trip) { trip.setState(new InProgressState()); }
    public TripStatus getStatus() { return TripStatus.DRIVER_ARRIVED; }
}