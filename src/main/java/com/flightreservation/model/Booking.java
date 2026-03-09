package com.flightreservation.model;

public class Booking {

    private long bookingId;
    private String journeyDate;   
    private int seats;
    private double totalPrice;
    private String status;
    private long flightId;
    private long userId;
    
    private String flightNumber;

    public long getBookingId() { 
    	
    	return bookingId; 
    	
    	}
    
    public void setBookingId(long bookingId) {
    	
    	this.bookingId = bookingId; 
    	
    	}

    public String getJourneyDate() { 
    	
    	return journeyDate; 
    	
    	}
    
    public void setJourneyDate(String journeyDate) {
    	
    	this.journeyDate = journeyDate; 
    	
    	}

    public int getSeats() { 
    	
    	return seats; 
    	
    	}
    
    public void setSeats(int seats) {
    	
    	this.seats = seats; 
    	
    	}

    public double getTotalPrice() {
    	
    	return totalPrice; 
    	
    	}
    
    public void setTotalPrice(double totalPrice) {
    	
    	this.totalPrice = totalPrice; 
    	
    	}

    public String getStatus() { 
    	
    	return status; 
    	
    	}
    
    public void setStatus(String status) {
    	
    	this.status = status;
    	
        }

    public long getFlightId() { 
    	
    	return flightId; 
    	
    	}
    
    public void setFlightId(long flightId) {
    	
    	this.flightId = flightId; 
    	
    	}

    public long getUserId() {
    	
    	return userId; 
    	
    	}
    
    public void setUserId(long userId) {
    	
    	this.userId = userId; 
    	
    	}
    
    public String getFlightNumber() {
    	
        return flightNumber;
        
        }

    public void setFlightNumber(String flightNumber) {
    	
        this.flightNumber = flightNumber;
        
       }
    
}
