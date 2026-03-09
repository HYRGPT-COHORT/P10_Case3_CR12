package com.flightreservation.service;

import com.flightreservation.model.Flight;
import com.flightreservation.model.FlightJourneyStatus;

import java.util.List;

public interface FlightService {

    List<Flight> search(String source, String destination);

    Flight getFlightById(long flightId);
    

    void addFlight(Flight flight);

    boolean flightNumberExists(String flightNumber);

    List<Flight> getAllFlights();
    
    
    List<FlightJourneyStatus> getUpcomingJourneys();

    List<FlightJourneyStatus> getCompletedJourneys();
}