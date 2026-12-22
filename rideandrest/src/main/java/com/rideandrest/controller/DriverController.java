package com.rideandrest.controller;

import com.rideandrest.model.Driver;
import com.rideandrest.service.RideService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DriverController {

    private final RideService service;

    public DriverController(RideService service) {
        this.service = service;
    }

    // Driver dashboard
    @GetMapping("/driver/{driverId}")
    public String dashboard(@PathVariable int driverId, Model model) {

        Driver driver = service.findDriver(driverId);

        if (driver == null) {
            return "redirect:/";
        }

        model.addAttribute("driver", driver);
        model.addAttribute("trips",
                service.getTripsForDriver(driverId));

        return "driver/dashboard";
    }


    @GetMapping("/test-driver")
@ResponseBody
public String testDriver() {
    return "DriverController is working!";
}

    // Driver advances their assigned trip
    @PostMapping("/driver/{driverId}/trips/{tripId}/advance")
    public String advance(@PathVariable int driverId,
                          @PathVariable int tripId) {
    
    System.out.println("DRIVER ADVANCE METHOD CALLED");
    System.out.println("Driver ID: " + driverId);
    System.out.println("Trip ID: " + tripId);
    
        service.advance(tripId, driverId);

        return "redirect:/driver/" + driverId;
    }

    @PostMapping("/driver/{driverId}/trips/{tripId}/refuse")
public String refuse(@PathVariable int driverId,
                     @PathVariable int tripId) {

    service.refuseTrip(tripId, driverId);

    return "redirect:/driver/" + driverId;
}

}