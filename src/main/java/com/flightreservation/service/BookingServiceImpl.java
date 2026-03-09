package com.flightreservation.service;

import com.flightreservation.dao.BookingDao;
import com.flightreservation.dao.TicketDao;
import com.flightreservation.model.Booking;
import com.flightreservation.model.Passenger;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class BookingServiceImpl implements BookingService {

    @Autowired private BookingDao bookingDAO;
    @Autowired private TicketDao ticketDao;

    @Override
    public long createBooking(Booking booking) {
        return bookingDAO.createBooking(booking);
    }

    @Override
    public void createTicket(Passenger passenger, long bookingId, String journeyDate, String seatNo) {
        ticketDao.createTicket(passenger, bookingId, journeyDate, seatNo);
    }
    
    @Override
    public int getBookedSeats(long flightId, String journeyDate) {
        return bookingDAO.getBookedSeats(flightId, journeyDate);
    }
    
    //user my booking
    @Override
    public List<Booking> getBookingsByUser(long userId) {
        return bookingDAO.getBookingsByUser(userId);
    }

    @Override
    public void cancelBooking(long bookingId) {

        
        bookingDAO.cancelBooking(bookingId);

        
        ticketDao.cancelTicketsByBookingId(bookingId);
    }

    @Override
    public Booking getBookingById(long bookingId) {
        return bookingDAO.getBookingById(bookingId);
    }
}
