package com.flightreservation.controller;

import com.flightreservation.model.Booking;
import com.flightreservation.model.Flight;
import com.flightreservation.model.Passenger;
import com.flightreservation.model.User;
import com.flightreservation.service.BookingService;
import com.flightreservation.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class PassengerController {

    @Autowired private BookingService bookingService;
    @Autowired private FlightService flightService;

    @GetMapping("/add-passenger")
    public String addPassengerPage(@RequestParam int count,
                                   @RequestParam long flightId,
                                   HttpSession session,
                                   Model model) {

        if (count <= 0) return "redirect:/book/" + flightId;

        model.addAttribute("passenger", new Passenger());
        model.addAttribute("count", count);
        model.addAttribute("flightId", flightId);
        model.addAttribute("current", 1);

        return "add-passenger";
    }

    @PostMapping("/save-passenger")
    public String savePassenger(@ModelAttribute Passenger passenger,
                                @RequestParam int count,
                                @RequestParam int current,
                                @RequestParam long flightId,
                                HttpSession session,
                                Model model) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            session.setAttribute("redirectAfterLogin", "/book/" + flightId);
            return "redirect:/login";
        }

        Booking booking = (Booking) session.getAttribute("booking");
        if (booking == null) return "redirect:/book/" + flightId;

        // Create booking once
        if (booking.getBookingId() <= 0) {
            Flight flight = flightService.getFlightById(flightId);

            booking.setUserId(user.getUserId());
            booking.setFlightId(flightId);
            booking.setSeats(count);
            booking.setStatus("CONFIRMED");
            booking.setTotalPrice(flight.getPricePerSeat() * count);

            long bookingId = bookingService.createBooking(booking);
            booking.setBookingId(bookingId);
            session.setAttribute("booking", booking);
        }

        // generate seat numbers
        String seatNo = "A" + current;

        // Save ticket with journey date from booking
        bookingService.createTicket(
            passenger,
            booking.getBookingId(),
            booking.getJourneyDate(),  
            seatNo
        );

        current++;

        if (current > count) {
            model.addAttribute("bookingId", booking.getBookingId());
            session.removeAttribute("booking");
            return "booking-confirmation";
        }

        model.addAttribute("passenger", new Passenger());
        model.addAttribute("count", count);
        model.addAttribute("current", current);
        model.addAttribute("flightId", flightId);

        return "add-passenger";
    }
}
