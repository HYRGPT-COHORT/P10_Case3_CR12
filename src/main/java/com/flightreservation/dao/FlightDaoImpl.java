package com.flightreservation.dao;

import com.flightreservation.model.Flight;
import com.flightreservation.model.FlightJourneyStatus;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Repository
public class FlightDaoImpl implements FlightDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Flight> findFlights(String source, String destination) {

        String sql = "SELECT * FROM flight WHERE LOWER(source)=LOWER(?) AND LOWER(destination)=LOWER(?)";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Flight.class),
                source,
                destination);
    }

    @Override
    public Flight getFlightById(long flightId) {

        String sql = "SELECT * FROM flight WHERE flight_id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(Flight.class),
                flightId
        );
    }
    
    
    
    //ADMIN Methods

    @Override
    public void addFlight(Flight flight) {

        String sql = "INSERT INTO flight (flight_number, source, destination, departure_time, arrival_time, capacity, price_per_seat) VALUES (?,?,?,?,?,?,?)";

        jdbcTemplate.update(sql,
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getCapacity(),
                flight.getPricePerSeat()
        );
    }

    @Override
    public boolean flightNumberExists(String flightNumber) {

        String sql = "SELECT COUNT(*) FROM flight WHERE flight_number=?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                flightNumber
        );

        return count != null && count > 0;
    }

    @Override
    public List<Flight> getAllFlights() {

        String sql = "SELECT * FROM flight";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Flight.class)
        );
    }
    
    
    
  //Upcoming

    @Override
    public List<FlightJourneyStatus> getUpcomingJourneys(){

    String sql = """
    SELECT 
    f.flight_number AS flightNumber,
    b.journey_date AS journeyDate,

    COUNT(t.pnr_no) AS totalPassengers,
    COUNT(DISTINCT b.booking_id) AS totalBookings,
    SUM(b.total_price) AS totalRevenue,

    DATEDIFF(b.journey_date , CURDATE()) AS daysUntilJourney

    FROM flight f
    JOIN booking b ON f.flight_id = b.flight_id
    LEFT JOIN ticket t ON b.booking_id = t.booking_id

    WHERE b.journey_date >= CURDATE()

    GROUP BY f.flight_number, b.journey_date
    ORDER BY b.journey_date
    """;

    return jdbcTemplate.query(
    sql,
    new BeanPropertyRowMapper<>(FlightJourneyStatus.class)
    );
    }



    //Completed


    @Override
    public List<FlightJourneyStatus> getCompletedJourneys(){

    String sql = """
    SELECT 
    f.flight_number AS flightNumber,
    b.journey_date AS journeyDate,

    COUNT(t.pnr_no) AS totalPassengers,
    COUNT(DISTINCT b.booking_id) AS totalBookings,
    SUM(b.total_price) AS totalRevenue,

    DATEDIFF(CURDATE() , b.journey_date) AS daysCompleted

    FROM flight f
    JOIN booking b ON f.flight_id = b.flight_id
    LEFT JOIN ticket t ON b.booking_id = t.booking_id

    WHERE b.journey_date < CURDATE()

    GROUP BY f.flight_number, b.journey_date
    ORDER BY b.journey_date DESC
    """;

    return jdbcTemplate.query(
    sql,
    new BeanPropertyRowMapper<>(FlightJourneyStatus.class)
    );
    }
   
    
    
    
}