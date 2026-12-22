package com.rideandrest.service;

import com.rideandrest.model.*;
import com.rideandrest.ride.Ride;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.rideandrest.model.TripStatus;
@Service
public class RideService {
    private final List<Driver> drivers = new ArrayList<>();
    private final Map<Integer, Trip> trips = new ConcurrentHashMap<>();

    @PostConstruct
    void seed() {
        drivers.add(new Driver(1, "Karim", "Toyota Corolla", 4.5,  new Location(36.30, 6.60)));
        drivers.add(new Driver(2, "Sara", "Hyundai Elantra", 4.2, new Location(36.32, 6.62)));
        drivers.add(new Driver(3, "Omar", "Kia Carnival", 4.9, new Location(36.50, 6.80)));
    }

    public synchronized Trip requestTrip(Rider rider, Location destination,
                                         Ride ride, DriverMatchingStrategy strategy) {
        List<Driver> available = drivers.stream().filter(Driver::isAvailable).toList();

        Driver driver = strategy.select(available, rider.getLocation())
                .orElseThrow(() -> new IllegalStateException("No drivers available"));

        double km = rider.getLocation().distanceTo(destination);
        driver.setAvailable(false);

        Trip trip = new Trip(rider, driver, ride, km, destination);
        trips.put(trip.getId(), trip);
        return trip;
    }

    public Trip find(int id) {
        return trips.get(id);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    // Find a driver using their ID
public Driver findDriver(int id) {
    return drivers.stream()
            .filter(driver -> driver.getId() == id)
            .findFirst()
            .orElse(null);
}

// Get all trips assigned to one driver
public List<Trip> getTripsForDriver(int driverId) {
    return trips.values().stream()
            .filter(trip -> trip.getDriver().getId() == driverId)
            .toList();
}

    public synchronized void refuseTrip(int tripId, int driverId) {

    Trip trip = trips.get(tripId);

    if (trip == null) {
        throw new IllegalArgumentException("Trip not found");
    }

    if (trip.getDriver().getId() != driverId) {
        throw new IllegalStateException(
                "This trip is not assigned to this driver"
        );
    }

    if (trip.getStatus() != TripStatus.REQUESTED) {
        throw new IllegalStateException(
                "Only requested trips can be refused"
        );
    }

    trip.refuse();

    // Make the driver available again
    trip.getDriver().setAvailable(true);
}
    // One button press in the UI = one State pattern transition
    public synchronized void advance(int tripId, int driverId) {

    Trip t = trips.get(tripId);

    if (t == null) {
        throw new IllegalArgumentException("Trip not found");
    }

    if (t.getDriver().getId() != driverId) {
        throw new IllegalStateException(
                "This trip is not assigned to this driver");
    }

    switch (t.getStatus()) {
        case REQUESTED -> t.accept();

        case ACCEPTED -> t.driverArrived();

        case DRIVER_ARRIVED -> t.start();

        case IN_PROGRESS -> {
            t.complete();

            Driver d = t.getDriver();
            d.setEarnings(d.getEarnings() + t.getFare() * 0.8);
            d.setLocation(t.getDestination());
            d.setAvailable(true);

            t.getRider().setLocation(t.getDestination());
        }

        case COMPLETED -> {
            // Nothing to do
        }
    }
}
}