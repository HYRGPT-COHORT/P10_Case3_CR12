package com.flightreservation.service;

import com.flightreservation.model.Booking;
import com.flightreservation.model.Passenger;
import java.util.List;

public interface BookingService {

    long createBooking(Booking booking);

    void createTicket(Passenger passenger, long bookingId, String journeyDate, String seatNo);

    int getBookedSeats(long flightId, String journeyDate);
    
    List<Booking> getBookingsByUser(long userId);

    void cancelBooking(long bookingId);

    Booking getBookingById(long bookingId);

}