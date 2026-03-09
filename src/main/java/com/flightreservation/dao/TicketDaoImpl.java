package com.flightreservation.dao;

import com.flightreservation.model.Passenger;
import com.flightreservation.model.Ticket;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TicketDaoImpl implements TicketDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void createTicket(Passenger passenger, long bookingId, String journeyDate, String seatNo) {

        String sql =
            "INSERT INTO ticket (passenger_name, gender, age, journey_date, seat_no, booking_id, status) " +
            "VALUES (?,?,?,?,?,?,?)";

        jdbcTemplate.update(
            sql,
            passenger.getName(),
            passenger.getGender(),
            passenger.getAge(),
            java.sql.Date.valueOf(journeyDate),   // expects yyyy-MM-dd
            seatNo,
            bookingId,
            "CONFIRMED"
        );
    }
    
    @Override
    public void cancelTicketsByBookingId(long bookingId) {

        String sql =
            "UPDATE ticket SET status='CANCELLED' WHERE booking_id=?";

        jdbcTemplate.update(sql, bookingId);
    }
    
    
    @Override
    public List<Ticket> getTicketsByBookingId(long bookingId) {

        String sql =
        "SELECT * FROM ticket WHERE booking_id=?";

        return jdbcTemplate.query(
            sql,
            new BeanPropertyRowMapper<>(Ticket.class),
            bookingId
        );
    }

}
