package com.rideandrest.model;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Rider {
    private final String name;
    @Setter private Location location;

    public Rider(String name, Location location) {
        this.name = name;
        this.location = location;
    }
}