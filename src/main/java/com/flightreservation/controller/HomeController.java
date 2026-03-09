package com.flightreservation.controller;

import com.flightreservation.model.SearchFlight;
import com.flightreservation.model.Flight;
import com.flightreservation.service.FlightService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private FlightService flightService;

    //HOME PAGE
    @GetMapping
    public String showHome(Model model) {

        model.addAttribute("searchFlight", new SearchFlight());

        return "home";
    }

    //SEARCH FLIGHTS
    @PostMapping("/search")
    public String searchFlights(
            @Valid @ModelAttribute("searchFlight") SearchFlight searchFlight,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {

            return "home";
        }

        List<Flight> flights =
                flightService.search(
                        searchFlight.getSource(),
                        searchFlight.getDestination()
                );

        model.addAttribute("flights", flights);

        // NO FLIGHTS FOUND
        if (flights.isEmpty()) {

            model.addAttribute(
                    "noFlightsMessage",
                    "No flights available for this route"
            );
        }

        return "home";
    }
}