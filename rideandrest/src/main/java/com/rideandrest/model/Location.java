package com.rideandrest.model;

public record Location(double x, double y) {
    public double distanceTo(Location o) {
        return Math.hypot(x - o.x, y - o.y);
    }
}