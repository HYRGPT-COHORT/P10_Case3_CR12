package com.flightreservation.exception;

public class FlightAlreadyExistsException extends RuntimeException {

    public FlightAlreadyExistsException(String message){
        super(message);
    }

}
