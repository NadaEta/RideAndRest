package com.rideandrest.service;

import com.rideandrest.model.Driver;
import com.rideandrest.model.Location;

import java.util.List;
import java.util.Optional;

public interface DriverMatchingStrategy {
    String name();
    Optional<Driver> select(List<Driver> availableDrivers, Location riderLocation);
}