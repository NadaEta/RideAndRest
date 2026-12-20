package com.rideandrest.model;

public class CompletedState extends AbstractTripState {
    public TripStatus getStatus() { return TripStatus.COMPLETED; }
}