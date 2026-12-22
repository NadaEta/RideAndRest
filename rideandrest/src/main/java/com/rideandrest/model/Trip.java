package com.rideandrest.model;

import com.rideandrest.ride.Ride;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.ToString;
@Getter 
@ToString
public class Trip {
    private static int counter = 1;

    private final int id = counter++;
    private final Rider rider;
    private final Driver driver;
    private final Ride ride;
    private final double km;
 
    @Getter(AccessLevel.NONE)
    private TripState state = new RequestedState();

    public Trip(Rider rider, Driver driver, Ride ride, double km) {
    this(rider, driver, ride, km, null);
}   

    public void setState(TripState state) { this.state = state; }

    // State pattern: delegate to the current state
    public void accept()        { state.accept(this); }
    public void refuse()        { state.refuse(this); }
    public void driverArrived() { state.driverArrived(this); }
    public void start()         { state.start(this); }
    public void complete()      { state.complete(this); }

    // Helpers so Thymeleaf can use ${trip.status}, ${trip.fare}, ${trip.description}
    public TripStatus getStatus()   { return state.getStatus(); }
    public double getFare()         { return ride.fare(km); }
    public String getDescription()  { return ride.description(); }

    private final Location destination;

public Trip(Rider rider, Driver driver, Ride ride, double km, Location destination) {
    this.rider = rider;
    this.driver = driver;
    this.ride = ride;
    this.km = km;
    this.destination = destination;
}

    public Location getDestination() {
        return destination;
    }

    
}