package com.rideandrest.model;

public class InProgressState extends AbstractTripState {
    public void complete(Trip trip) { trip.setState(new CompletedState()); }
    public TripStatus getStatus() { return TripStatus.IN_PROGRESS; }
}