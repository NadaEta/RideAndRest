package com.rideandrest.model;

public class RejectedState extends AbstractTripState {

    @Override
    public TripStatus getStatus() {
        return TripStatus.REJECTED;
    }
}