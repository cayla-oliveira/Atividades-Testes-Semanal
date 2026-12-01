package com.manning.junitbook.airport;

public class EconomyFlight extends Flight {

    public EconomyFlight(String id, int maxPassengers) {
        super(id, maxPassengers);
    }

    @Override
    public boolean addPassenger(Passenger passenger) {
        if (!canAddPassenger(passenger)) {
            return false;
        }
        return passengers.add(passenger);
    }

    @Override
    public boolean removePassenger(Passenger passenger) {
        if (!passenger.isVip()) {
            return passengers.remove(passenger);
        }
        return false;
    }
}