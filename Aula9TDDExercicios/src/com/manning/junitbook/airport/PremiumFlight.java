package com.manning.junitbook.airport;

public class PremiumFlight extends Flight {

    public PremiumFlight(String id, int maxPassengers) {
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
        return passengers.remove(passenger);
    }
}