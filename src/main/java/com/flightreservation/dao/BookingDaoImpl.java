package com.flightreservation.dao;

import com.flightreservation.model.Booking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

@Repository
public class BookingDaoImpl implements BookingDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public long createBooking(Booking booking) {

        String sql =
            "INSERT INTO booking (booking_date, journey_date, seats, total_price, status, flight_id, user_id) " +
            "VALUES (CURRENT_DATE, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setDate(1, java.sql.Date.valueOf(booking.getJourneyDate())); // yyyy-MM-dd required
            ps.setInt(2, booking.getSeats());
            ps.setDouble(3, booking.getTotalPrice());
            ps.setString(4, booking.getStatus());
            ps.setLong(5, booking.getFlightId());
            ps.setLong(6, booking.getUserId());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key == null) throw new IllegalStateException("No booking_id returned after insert.");
        return key.longValue();
    }
    
    @Override
    public int getBookedSeats(long flightId, String journeyDate) {

        String sql =
            "SELECT IFNULL(SUM(seats),0) FROM booking " +
            "WHERE flight_id=? AND journey_date=? AND status='CONFIRMED'";

        Integer seats = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                flightId,
                java.sql.Date.valueOf(journeyDate)
        );

        return seats == null ? 0 : seats;
    }
    
    @Override
    public List<Booking> getBookingsByUser(long userId) {

        String sql =
            "SELECT b.*, f.flight_number AS flightNumber " +
            "FROM booking b " +
            "JOIN flight f ON b.flight_id = f.flight_id " +
            "WHERE b.user_id=? " +
            "ORDER BY b.booking_id DESC";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Booking.class),
                userId
        );
    }


    @Override
    public void cancelBooking(long bookingId) {

        String sql =
            "UPDATE booking SET status='CANCELLED' WHERE booking_id=?";

        jdbcTemplate.update(sql, bookingId);
    }


    @Override
    public Booking getBookingById(long bookingId) {

        String sql =
            "SELECT * FROM booking WHERE booking_id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(Booking.class),
                bookingId
        );
    }
}
