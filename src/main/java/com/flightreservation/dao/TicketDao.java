package com.flightreservation.dao;

import java.util.List;

import com.flightreservation.model.Passenger;
import com.flightreservation.model.Ticket;

public interface TicketDao {

    void createTicket(Passenger passenger, long bookingId, String journeyDate, String seatNo);

    
    void cancelTicketsByBookingId(long bookingId);
    
    List<Ticket> getTicketsByBookingId(long bookingId);

}