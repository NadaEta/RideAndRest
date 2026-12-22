package com.rideandrest.model;

public record Location(double latitude, double longitude) {

    public double distanceTo(Location other) {

        final double EARTH_RADIUS = 6371.0;

        double lat1 = Math.toRadians(latitude);
        double lat2 = Math.toRadians(other.latitude);

        double deltaLat = Math.toRadians(
                other.latitude - latitude
        );

        double deltaLng = Math.toRadians(
                other.longitude - longitude
        );

        double a =
                Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLng / 2) * Math.sin(deltaLng / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
        );

        return EARTH_RADIUS * c;
    }
}
