package com.manning.junitbook.airport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Flight {

    private String id;
    private int maxPassengers;
    protected List<Passenger> passengers = new ArrayList<>();

    public Flight(String id, int maxPassengers) {
        if (maxPassengers < 0) {
            throw new IllegalArgumentException("Capacidade máxima não pode ser negativa");
        }
        this.id = id;
        this.maxPassengers = maxPassengers;
    }

    public String getId() {
        return id;
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    public List<Passenger> getPassengers() {
        return Collections.unmodifiableList(passengers);
    }

    protected boolean canAddPassenger(Passenger passenger) {
        if (passenger == null) {
            return false;
        }
        if (passengers.size() >= maxPassengers) {
            return false;
        }
        if (passengers.contains(passenger)) {
            return false;
        }
        return true;
    }

    public abstract boolean addPassenger(Passenger passenger);

    public abstract boolean removePassenger(Passenger passenger);
}