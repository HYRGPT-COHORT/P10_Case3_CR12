package com.flightreservation.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// LOGGER IMPORT
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ControllerAdvice
public class GlobalExceptionHandler {

    
    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // email
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public String handleEmailException(
            EmailAlreadyExistsException ex,
            Model model){

        logger.error("EmailAlreadyExistsException occurred: {}", ex.getMessage());

        model.addAttribute("errorMessage", ex.getMessage());

        return "error";
    }

    // flight
    @ExceptionHandler(FlightAlreadyExistsException.class)
    public String handleFlightException(
            FlightAlreadyExistsException ex,
            Model model){

        logger.error("FlightAlreadyExistsException occurred: {}", ex.getMessage());

        model.addAttribute("errorMessage", ex.getMessage());

        return "error";
        
        
    }
    
    // invalid route
    @ExceptionHandler(InvalidRouteException.class)
    public String handleInvalidRouteException(
            InvalidRouteException ex,
            Model model){

        logger.error("InvalidRouteException occurred: {}", ex.getMessage());

        model.addAttribute("errorMessage", ex.getMessage());

        return "error";
    }

    // general exception
    @ExceptionHandler(Exception.class)
    public String handleGenericException(
            Exception ex,
            Model model){

        logger.error("Unhandled exception occurred", ex);

        model.addAttribute("errorMessage","Something went wrong");

        return "error";
    }

}