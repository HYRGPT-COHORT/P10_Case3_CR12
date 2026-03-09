package com.flightreservation.dao;

import java.util.List;

import com.flightreservation.model.Booking;

public interface BookingDao {

    long createBooking(Booking booking);

    int getBookedSeats(long flightId, String journeyDate);
    
    List<Booking> getBookingsByUser(long userId);

    void cancelBooking(long bookingId);

    Booking getBookingById(long bookingId);

}