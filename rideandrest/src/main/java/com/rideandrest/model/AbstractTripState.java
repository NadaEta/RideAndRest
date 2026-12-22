package com.rideandrest.model;

public abstract class AbstractTripState implements TripState {
    protected void invalidTransition() {
        throw new IllegalStateException("Invalid trip status transition!");
    }
    public void accept(Trip trip)        { invalidTransition(); }
    public void refuse(Trip trip)        { invalidTransition(); }
    public void driverArrived(Trip trip) { invalidTransition(); }
    public void start(Trip trip)         { invalidTransition(); }
    public void complete(Trip trip)      { invalidTransition(); }
}