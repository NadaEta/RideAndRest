package com.rideandrest.service;

import com.rideandrest.model.Driver;
import com.rideandrest.model.Location;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestDriverStrategy implements DriverMatchingStrategy {
    public String name() { return "Nearest driver"; }

    public Optional<Driver> select(List<Driver> drivers, Location from) {
        return drivers.stream()
                .min(Comparator.comparingDouble(d -> d.getLocation().distanceTo(from)));
    }
}