package com.rideandrest.controller;

import com.rideandrest.model.*;
import com.rideandrest.ride.*;
import com.rideandrest.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RideController {

    private final RideService service;

    public RideController(RideService service) {
        this.service = service;
    }

    // Shows the empty form
    @GetMapping("/")
    public String home(Model model) {
        System.out.println("HOME METHOD CALLED");

        System.out.println("========== HOME METHOD CALLED ==========");

    TripRequestForm form = new TripRequestForm();

    model.addAttribute("form", form);
    model.addAttribute("rideTypes", RideType.values());

    System.out.println("FORM: " + model.getAttribute("form"));

    return "index";
        /*model.addAttribute("form", new TripRequestForm());
        model.addAttribute("rideTypes", RideType.values());
        return "index";*/
    }

    // Receives the submitted form
    @PostMapping("/trips")
    public String request(@Valid @ModelAttribute("form") TripRequestForm form,
                          BindingResult result,
                          Model model) {

        model.addAttribute("rideTypes", RideType.values());

        if (result.hasErrors()) {
            return "index";            // show the form again with error messages
        }

       Ride ride = RideFactory.forType(form.getType()).createRide();    // Factory Method             // Factory
        if (form.isChildSeat()) ride = new ChildSeat(ride);              // Decorator
        if (form.isLuggage())   ride = new ExtraLuggage(ride);
        if (form.isSurge())     ride = new SurgePricing(ride, 1.5);

        DriverMatchingStrategy strategy =                                // Strategy
                form.getMatching().equals("rating")
                        ? new TopRatedDriverStrategy()
                        : new NearestDriverStrategy();

       Location pickup = new Location(
        form.getPickupLatitude(),
        form.getPickupLongitude()
);

Location destination = new Location(
        form.getDestinationLatitude(),
        form.getDestinationLongitude()
);

Rider rider = new Rider("Guest", pickup);
        try {
            Trip trip = service.requestTrip(rider, destination, ride, strategy);
            return "redirect:/trips/" + trip.getId();
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());   // "No drivers available"
            return "index";
        }
    }

    // Shows one trip
    @GetMapping("/trips/{id}")
    public String show(@PathVariable int id, Model model) {
        model.addAttribute("trip", service.find(id));
        return "trip";
    }

    @GetMapping("/trips/{id}/status")
@ResponseBody
public String getTripStatus(@PathVariable int id) {
    Trip trip = service.find(id);

    if (trip == null) {
        return "NOT_FOUND";
    }

    return trip.getStatus().name();
}
    // The "Next step" button
    /*@PostMapping("/trips/{id}/advance")
    public String advance(@PathVariable int id) {
        service.advance(id);
        return "redirect:/trips/" + id;
    }*/ 
}