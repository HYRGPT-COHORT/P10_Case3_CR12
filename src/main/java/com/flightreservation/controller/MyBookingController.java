package com.flightreservation.controller;

import com.flightreservation.model.Booking;
import com.flightreservation.model.User;
import com.flightreservation.model.Ticket;
import com.flightreservation.dao.TicketDao;
import com.flightreservation.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class MyBookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private TicketDao ticketDao;

    // MY BOOKINGS
    @GetMapping("/user-dashboard/my-bookings")
    public String myBookings(HttpSession session,
                             Model model) {

        User user = (User) session.getAttribute("loggedUser");

        List<Booking> bookings =
                bookingService.getBookingsByUser(
                        user.getUserId()
                );

        model.addAttribute("bookings", bookings);

        return "my-bookings";
    }


    @GetMapping("/cancel-booking/{bookingId}")
    public String cancelBooking(@PathVariable long bookingId) {

        bookingService.cancelBooking(bookingId);

        return "redirect:/user-dashboard/my-bookings";
    }


    @GetMapping("/view-ticket/{bookingId}")
    public String viewTicket(@PathVariable long bookingId,
                             Model model) {

        Booking booking =
                bookingService.getBookingById(bookingId);

        List<Ticket> tickets =
                ticketDao.getTicketsByBookingId(bookingId);

        model.addAttribute("booking", booking);
        model.addAttribute("tickets", tickets);

        return "view-ticket";
    }
}