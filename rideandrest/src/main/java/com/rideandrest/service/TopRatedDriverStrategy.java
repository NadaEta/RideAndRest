package com.rideandrest.service;

import com.rideandrest.model.Driver;
import com.rideandrest.model.Location;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TopRatedDriverStrategy implements DriverMatchingStrategy {
    public String name() { return "Top-rated driver"; }

    public Optional<Driver> select(List<Driver> drivers, Location from) {
        Comparator<Driver> byRating =
                Comparator.comparingDouble(Driver::getRating).reversed();
        return drivers.stream()
                .min(byRating.thenComparingDouble(d -> d.getLocation().distanceTo(from)));
    }
}