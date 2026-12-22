package com.rideandrest.model;

public class RequestedState extends AbstractTripState {
    public void accept(Trip trip) { 
        trip.setState(new AcceptedState()); }
    public void refuse(Trip trip) { 
        trip.setState(new RejectedState()); }
    public TripStatus getStatus() { return TripStatus.REQUESTED; }
}