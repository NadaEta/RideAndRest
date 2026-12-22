
document.addEventListener("DOMContentLoaded", function () {

    // 1. Initialize the map (default view: Constantine, Algeria)
    const map = L.map("map").setView([36.3, 6.6], 10);

    // 2. Load OpenStreetMap tiles
    L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
        attribution: '&copy; OpenStreetMap contributors'
    }).addTo(map);

    // 3. Markers and route
    let pickupMarker = null;
    let destinationMarker = null;
    let routeLine = null;

    let selectionMode = "pickup";

    // 4. Get coordinate inputs
    const pickupLat = document.getElementById("pickupLatitude");
    const pickupLng = document.getElementById("pickupLongitude");

    const destinationLat = document.getElementById("destinationLatitude");
    const destinationLng = document.getElementById("destinationLongitude");

    const status = document.getElementById("selectionStatus");

    // 5. Select pickup mode
    document.getElementById("pickupBtn").addEventListener("click", function () {
        selectionMode = "pickup";
        status.textContent = "Click on the map to select your pickup location.";
    });

    // 6. Select destination mode
    document.getElementById("destinationBtn").addEventListener("click", function () {
        selectionMode = "destination";
        status.textContent = "Click on the map to select your destination.";
    });

    // 7. Create or move a marker
    function setLocation(lat, lng, type) {

        if (type === "pickup") {

            if (pickupMarker) {
                pickupMarker.setLatLng([lat, lng]);
            } else {
                pickupMarker = L.marker([lat, lng], {
                    draggable: true
                }).addTo(map);

                pickupMarker.bindPopup("Pickup location");

                pickupMarker.on("dragend", function () {
                    const position = pickupMarker.getLatLng();
                    setLocation(position.lat, position.lng, "pickup");
                });
            }

            pickupLat.value = lat;
            pickupLng.value = lng;

        } else {

            if (destinationMarker) {
                destinationMarker.setLatLng([lat, lng]);
            } else {
                destinationMarker = L.marker([lat, lng], {
                    draggable: true
                }).addTo(map);

                destinationMarker.bindPopup("Destination");

                destinationMarker.on("dragend", function () {
                    const position = destinationMarker.getLatLng();
                    setLocation(position.lat, position.lng, "destination");
                });
            }

            destinationLat.value = lat;
            destinationLng.value = lng;
        }

        updateRoute();
    }

    // 8. Draw a line between pickup and destination
    function updateRoute() {

        if (pickupMarker && destinationMarker) {

            const points = [
                pickupMarker.getLatLng(),
                destinationMarker.getLatLng()
            ];

            if (routeLine) {
                map.removeLayer(routeLine);
            }

            routeLine = L.polyline(points, {
                color: "blue",
                weight: 4
            }).addTo(map);

            map.fitBounds(routeLine.getBounds(), {
                padding: [40, 40],
                maxZoom: 15
            });

            status.textContent =
                "Both locations selected! You can move either marker.";
        }
    }

    // 9. Handle map clicks
    map.on("click", function (event) {

        const lat = event.latlng.lat;
        const lng = event.latlng.lng;

        setLocation(lat, lng, selectionMode);

        if (selectionMode === "pickup") {
            selectionMode = "destination";
            status.textContent =
                "Pickup selected. Now choose your destination.";
        }
    });

    // 10. Detect current location
    if (navigator.geolocation) {

        navigator.geolocation.getCurrentPosition(

            function (position) {

                const lat = position.coords.latitude;
                const lng = position.coords.longitude;

                setLocation(lat, lng, "pickup");

                map.setView([lat, lng], 15);

                selectionMode = "destination";

                status.textContent =
                    "Pickup detected! Now select your destination.";
            },

            function () {
                status.textContent =
                    "Could not detect your location. Click the map to select pickup.";
            }
        );

    } else {

        status.textContent =
            "Your browser does not support location detection. Select pickup manually.";
    }

});
