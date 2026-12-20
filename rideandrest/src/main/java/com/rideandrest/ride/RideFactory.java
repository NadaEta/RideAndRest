package com.rideandrest.ride;

import com.rideandrest.model.RideType;

public abstract class RideFactory {
    public abstract Ride createRide();

     public static RideFactory forType(RideType type) {
        return switch (type) {
            case ECONOMY -> new EconomyRideFactory();
            case COMFORT -> new ComfortRideFactory();
            case XL      -> new XLRideFactory();
        };
    }
}