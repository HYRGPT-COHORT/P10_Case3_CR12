package com.flightreservation.controller;


import com.flightreservation.model.Booking;
import com.flightreservation.model.Flight;
import com.flightreservation.service.FlightService;
import com.flightreservation.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDate;


@Controller
public class BookingController {

    @Autowired
    private FlightService flightService;
    


    
    @Autowired
    private BookingService bookingService;

    
    // LOAD BOOKING PAGE
    
    @GetMapping("/book/{flightId}")
    public String showBookingPage(@PathVariable long flightId,
                                  HttpSession session,
                                  Model model) {

        if (session.getAttribute("loggedUser") == null) {

            session.setAttribute("redirectAfterLogin", "/book/" + flightId);

            return "redirect:/login";
        }

        Flight flight = flightService.getFlightById(flightId);

        Booking booking = new Booking();
        booking.setFlightId(flightId);

        model.addAttribute("flight", flight);
        model.addAttribute("booking", booking);
        
        

        return "booking-form";
    }


    // CHECK SEAT AVAILABILITY
    @PostMapping("/check-seat")
    public String checkSeats(@ModelAttribute Booking booking,
                             HttpSession session,
                             Model model) {

        Flight flight = flightService.getFlightById(booking.getFlightId());

        int requested = booking.getSeats();

      
        // DATE VALIDATION
        LocalDate today = LocalDate.now();
        LocalDate journeyDate = LocalDate.parse(booking.getJourneyDate());

        if (journeyDate.isBefore(today)) {

            model.addAttribute("flight", flight);
            model.addAttribute("booking", booking);

            model.addAttribute(
                    "seatError",
                    "Journey date cannot be in the past. Please select today or a future date."
            );

            return "booking-form";
        }


        // PASSENGER VALIDATION
        if (requested <= 0) {

            model.addAttribute("flight", flight);
            model.addAttribute("booking", booking);

            model.addAttribute(
                    "seatError",
                    "Passengers must be at least 1."
            );

            return "booking-form";
        }

        if (requested > 10) {

            model.addAttribute("flight", flight);
            model.addAttribute("booking", booking);

            model.addAttribute(
                    "seatError",
                    "Maximum 10 passengers allowed."
            );

            return "booking-form";
        }


        // CHECK ALREADY BOOKED SEATS FOR THIS DATE
        int bookedSeats = bookingService.getBookedSeats(
                booking.getFlightId(),
                booking.getJourneyDate()
        );

        int remainingSeats = flight.getCapacity() - bookedSeats;

        if (requested > remainingSeats) {

            model.addAttribute("flight", flight);
            model.addAttribute("booking", booking);

            model.addAttribute(
                    "seatError",
                    "Only " + remainingSeats + " seats available for this date!"
            );

            return "booking-form";
        }

        
        session.setAttribute("booking", booking);

        return "redirect:/add-passenger?count="
                + requested
                + "&flightId="
                + booking.getFlightId();
    }
    
    

    
    
    
    
}