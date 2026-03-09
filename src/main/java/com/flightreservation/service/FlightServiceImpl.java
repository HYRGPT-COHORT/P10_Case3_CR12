package com.flightreservation.service;

import com.flightreservation.dao.FlightDao;
import com.flightreservation.model.Flight;
import com.flightreservation.model.FlightJourneyStatus;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.flightreservation.exception.FlightAlreadyExistsException;



@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightDao flightDao;

    @Override
    public List<Flight> search(String source, String destination) {

        return flightDao.findFlights(source, destination);
    }

    @Override
    public Flight getFlightById(long flightId) {

        return flightDao.getFlightById(flightId);
    }
    
    
 // admin add flight

    @Override
    public void addFlight(Flight flight){

        if(flightDao.flightNumberExists(flight.getFlightNumber())){
            throw new FlightAlreadyExistsException("Flight number already exists");
        }

        flightDao.addFlight(flight);
    }

    @Override
    public boolean flightNumberExists(String flightNumber) {

        return flightDao.flightNumberExists(flightNumber);
    }

    @Override
    public List<Flight> getAllFlights() {

        return flightDao.getAllFlights();
    }
    
    
    
    @Override
    public List<FlightJourneyStatus> getUpcomingJourneys(){
    return flightDao.getUpcomingJourneys();
    }

    @Override
    public List<FlightJourneyStatus> getCompletedJourneys(){
    return flightDao.getCompletedJourneys();
    }
}