package com.rideandrest.service;

import com.rideandrest.model.*;
import com.rideandrest.ride.Ride;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RideService {
    private final List<Driver> drivers = new ArrayList<>();
    private final Map<Integer, Trip> trips = new ConcurrentHashMap<>();

    @PostConstruct
    void seed() {
        drivers.add(new Driver("Karim", "Toyota Corolla", 4.2, new Location(1, 1)));
        drivers.add(new Driver("Sara", "Hyundai Elantra", 4.9, new Location(5, 5)));
        drivers.add(new Driver("Omar", "Kia Carnival", 4.5, new Location(9, 2)));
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

    // One button press in the UI = one State pattern transition
    public synchronized void advance(int id) {
        Trip t = trips.get(id);
        if (t == null) return;

        switch (t.getStatus()) {
            case REQUESTED      -> t.accept();
            case ACCEPTED       -> t.driverArrived();
            case DRIVER_ARRIVED -> t.start();
            case IN_PROGRESS    -> {
            t.complete();
            Driver d = t.getDriver();
            d.setEarnings(d.getEarnings() + t.getFare() * 0.8);
            d.setLocation(t.getDestination());
            d.setAvailable(true);
             t.getRider().setLocation(t.getDestination());
          }
            case COMPLETED      -> { }
        }
    }
}