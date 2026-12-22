package com.rideandrest.model;

public interface TripState {
    void accept(Trip trip);
    void refuse(Trip trip);
    void driverArrived(Trip trip);
    void start(Trip trip);
    void complete(Trip trip);
    TripStatus getStatus();
}