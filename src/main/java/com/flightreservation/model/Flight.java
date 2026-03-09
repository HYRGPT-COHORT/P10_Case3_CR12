package com.flightreservation.model;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class Flight {

	private Long flightId;

    @NotBlank(message="Flight Number is required")
    private String flightNumber;

    @NotBlank(message="Source is required")
    private String source;

    @NotBlank(message="Destination is required")
    private String destination;

    @NotBlank(message="Departure time is required")
    private String departureTime;

    @NotBlank(message="Arrival time is required")
    private String arrivalTime;
    
    @NotNull(message="Capacity time is required")
    @Min(value = 1, message = "Capacity must be greater than 0")
    private Integer capacity;
    
    @NotNull(message="Capacity time is required")
    @DecimalMin(value = "1.0", message = "Price must be greater than 0")
    private Double pricePerSeat;

    public Long getFlightId() {
    	
        return flightId;
        
    }

    public void setFlightId(Long flightId) {
    	
        this.flightId = flightId;
        
    }

    public String getFlightNumber() {
    	
        return flightNumber;
        
    }

    public void setFlightNumber(String flightNumber) {
    	
        this.flightNumber = flightNumber;
        
    }

    public String getSource() {
    	
        return source;
        
    }

    public void setSource(String source) {
    	
        this.source = source;
        
    }

    public String getDestination() {
    	
        return destination;
        
    }

    public void setDestination(String destination) {
    	
        this.destination = destination;
        
    }

    public String getDepartureTime() {
    	
        return departureTime;
        
    }

    public void setDepartureTime(String departureTime) {
    	
        this.departureTime = departureTime;
        
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Integer getCapacity() {
    	
        return capacity;
        
    }

    public void setCapacity(Integer capacity) {
    	
        this.capacity = capacity;
        
    }

    public Double getPricePerSeat() {
    	
        return pricePerSeat;
        
    }

    public void setPricePerSeat(Double pricePerSeat) {
    	
        this.pricePerSeat = pricePerSeat;
        
    }
}