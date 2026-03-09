package com.flightreservation.dao;

import com.flightreservation.model.Flight;
import com.flightreservation.model.FlightJourneyStatus;

import java.util.List;

public interface FlightDao {

    List<Flight> findFlights(String source, String destination);

    Flight getFlightById(long flightId);
    
    
    //For admin
    
    void addFlight(Flight flight);

    boolean flightNumberExists(String flightNumber);

    List<Flight> getAllFlights();
    
    
    //For view flight
    
    List<FlightJourneyStatus> getUpcomingJourneys();

    List<FlightJourneyStatus> getCompletedJourneys();
    
    
}