package com.manning.junitbook.airport;

public class BusinessFlight extends Flight {

    public BusinessFlight(String id, int maxPassengers) {
        super(id, maxPassengers);
    }

    @Override
    public boolean addPassenger(Passenger passenger) {
        if (passenger != null && passenger.isVip() && canAddPassenger(passenger)) {
            return passengers.add(passenger);
        }
        return false;
    }

    @Override
    public boolean removePassenger(Passenger passenger) {
        return false;
    }
}