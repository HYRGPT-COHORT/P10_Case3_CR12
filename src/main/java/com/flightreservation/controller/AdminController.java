package com.flightreservation.controller;

import com.flightreservation.exception.FlightAlreadyExistsException;
import com.flightreservation.exception.InvalidRouteException;

import com.flightreservation.model.Flight;
import com.flightreservation.model.FlightJourneyStatus;
import com.flightreservation.model.User;
import com.flightreservation.service.FlightService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import org.springframework.validation.BindingResult;

import javax.servlet.http.HttpSession;
import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
@RequestMapping("/admin")
public class AdminController {

    // LOGGER OBJECT
    private static final Logger logger =
            LoggerFactory.getLogger(AdminController.class);

    @Autowired
    private FlightService flightService;


    // ADMIN DASHBOARD

    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession session){

        logger.info("Admin dashboard requested");

        User user = (User) session.getAttribute("loggedUser");

        if(user == null){
            logger.warn("Unauthorized access attempt to admin dashboard");
            return "redirect:/login";
        }

        if(!user.getRole().equalsIgnoreCase("ADMIN")){
            logger.warn("Non-admin user attempted to access admin dashboard: {}", user.getEmail());
            return "redirect:/user-dashboard";
        }

        logger.info("Admin dashboard opened successfully for {}", user.getEmail());

        return "admin-dashboard";
    }


    // ADD FLIGHT PAGE

    @GetMapping("/add-flight")
    public String addFlightPage(HttpSession session, Model model){

        logger.info("Admin requested Add Flight page");

        User user = (User) session.getAttribute("loggedUser");

        if(user == null){
            logger.warn("Unauthorized attempt to access Add Flight page");
            return "redirect:/login";
        }

        model.addAttribute("flight", new Flight());

        return "add-flight";
    }


    // SAVE FLIGHT

    @PostMapping("/save-flight")
    public String saveFlight(
            @Valid @ModelAttribute("flight") Flight flight,
            BindingResult result,
            Model model){

        logger.info("Attempting to add new flight: {}", flight.getFlightNumber());

        boolean hasBusinessError = false;

        // Handle Numeric Conversion Errors
        if(result.hasFieldErrors("capacity")){
            logger.warn("Invalid capacity value entered");
            result.rejectValue(
                    "capacity",
                    "error.flight",
                    "Capacity must contain only numbers"
            );
        }

        if(result.hasFieldErrors("pricePerSeat")){
            logger.warn("Invalid price value entered");
            result.rejectValue(
                    "pricePerSeat",
                    "error.flight",
                    "Price must contain only numbers"
            );
        }

        //Flight Number Duplicate Check  EXCEPTION
        if(flight.getFlightNumber() != null &&
                !flight.getFlightNumber().isEmpty() &&
                !result.hasFieldErrors("flightNumber")){

            if(flightService.flightNumberExists(flight.getFlightNumber())){

                logger.error("Flight already exists: {}", flight.getFlightNumber());

                throw new FlightAlreadyExistsException("Flight Number already exists");

            }
        }


        // Source cannot be numbers
        if(flight.getSource() != null &&
                !flight.getSource().isEmpty() &&
                !result.hasFieldErrors("source")){

            if(flight.getSource().matches("\\d+")){

                logger.warn("Invalid source entered: {}", flight.getSource());

                result.rejectValue(
                        "source",
                        "error.flight",
                        "Source cannot contain only numbers"
                );

                hasBusinessError = true;
            }
        }


        //Destination cannot be numbers
        if(flight.getDestination() != null &&
                !flight.getDestination().isEmpty() &&
                !result.hasFieldErrors("destination")){

            if(flight.getDestination().matches("\\d+")){

                logger.warn("Invalid destination entered: {}", flight.getDestination());

                result.rejectValue(
                        "destination",
                        "error.flight",
                        "Destination cannot contain only numbers"
                );

                hasBusinessError = true;
            }
        }


     //Source Destination Same Validation EXCEPTION
        if(flight.getSource() != null &&
                flight.getDestination() != null &&
                !result.hasFieldErrors("source") &&
                !result.hasFieldErrors("destination")){

            if(flight.getSource().equalsIgnoreCase(flight.getDestination())){

                logger.error("Invalid route: Source and Destination are same");

                throw new InvalidRouteException("Source and Destination cannot be the same");

            }
        }


        //Time Validation
        if(flight.getDepartureTime() != null &&
                flight.getArrivalTime() != null &&
                !result.hasFieldErrors("departureTime") &&
                !result.hasFieldErrors("arrivalTime")){

            if(flight.getDepartureTime().compareTo(flight.getArrivalTime()) >= 0){

                logger.warn("Invalid time entered. Arrival before departure");

                result.rejectValue(
                        "arrivalTime",
                        "error.flight",
                        "Arrival time must be after Departure time"
                );

                hasBusinessError = true;
            }
        }


     //Capacity Validation
        if(!result.hasFieldErrors("capacity")) {

            if(flight.getCapacity() == null){

                logger.warn("Capacity is empty");

                result.rejectValue(
                        "capacity",
                        "error.flight",
                        "Capacity is required"
                );

                hasBusinessError = true;

            }
            else if(flight.getCapacity() <= 0){

                logger.warn("Invalid capacity value: {}", flight.getCapacity());

                result.rejectValue(
                        "capacity",
                        "error.flight",
                        "Capacity must be greater than 0"
                );

                hasBusinessError = true;

            }
            else if(flight.getCapacity() > 1000){

                logger.warn("Capacity exceeds limit: {}", flight.getCapacity());

                result.rejectValue(
                        "capacity",
                        "error.flight",
                        "Capacity cannot exceed 1000"
                );

                hasBusinessError = true;
            }
        }

        //Price Validation
        if(flight.getPricePerSeat() != null &&
                !result.hasFieldErrors("pricePerSeat")){

            if(flight.getPricePerSeat() <= 0){

                logger.warn("Invalid price value: {}", flight.getPricePerSeat());

                result.rejectValue(
                        "pricePerSeat",
                        "error.flight",
                        "Price must be greater than 0"
                );

                hasBusinessError = true;
            }
        }


        //Return if any validation failed
        if(result.hasErrors() || hasBusinessError){

            logger.warn("Flight creation failed due to validation errors");

            return "add-flight";
        }


        //SAVE FLIGHT
        logger.info("Saving flight: {}", flight.getFlightNumber());

        flightService.addFlight(flight);

        logger.info("Flight added successfully: {}", flight.getFlightNumber());

        model.addAttribute("flightNumber", flight.getFlightNumber());

        return "flight-success";
    }



    //VIEW FLIGHTS

    @GetMapping("/view-flights")
    public String viewFlights(HttpSession session, Model model){

        logger.info("Admin requested view flights page");

        User user = (User) session.getAttribute("loggedUser");

        if(user == null){
            logger.warn("Unauthorized attempt to access view flights page");
            return "redirect:/login";
        }

        if(!user.getRole().equalsIgnoreCase("ADMIN")){
            logger.warn("Non-admin attempted to access view flights: {}", user.getEmail());
            return "redirect:/user-dashboard";
        }

        
        List<FlightJourneyStatus> upcomingFlights =
                flightService.getUpcomingJourneys();

        
        List<FlightJourneyStatus> completedFlights =
                flightService.getCompletedJourneys();

        logger.info("Flights fetched successfully");

        model.addAttribute("upcomingFlights", upcomingFlights);
        model.addAttribute("completedFlights", completedFlights);

        return "view-flights";
    }

}