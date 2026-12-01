package com.manning.junitbook.airport;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class AirportTest {

    @Nested
    @DisplayName("Given there is an economy flight")
    class EconomyFlightTest {

        private Flight economyFlight;
        private Passenger mike;
        private Passenger james;

        @BeforeEach
        void setUp() {
            economyFlight = new EconomyFlight("1", 2);
            mike = new Passenger("Mike", false);
            james = new Passenger("James", true);
        }

        @Test
        @DisplayName("When you add a regular passenger, then he can be added and removed")
        void regularPassengerAddedAndRemoved() {
            assertAll("Regular passenger in economy flight",
                () -> assertTrue(economyFlight.addPassenger(mike)),
                () -> assertEquals(1, economyFlight.getPassengers().size()),
                () -> assertEquals("Mike", economyFlight.getPassengers().get(0).getName()),
                () -> assertTrue(economyFlight.removePassenger(mike)),
                () -> assertEquals(0, economyFlight.getPassengers().size())
            );
        }

        @Test
        @DisplayName("When you add a VIP passenger, then he can be added but not removed")
        void vipPassengerAddedButNotRemoved() {
            assertAll("VIP passenger in economy flight",
                () -> assertTrue(economyFlight.addPassenger(james)),
                () -> assertEquals(1, economyFlight.getPassengers().size()),
                () -> assertFalse(economyFlight.removePassenger(james)),
                () -> assertEquals(1, economyFlight.getPassengers().size())
            );
        }

        @Test
        @DisplayName("When you add the same passenger twice, the second attempt is rejected")
        void duplicatePassengerRejected() {
            assertTrue(economyFlight.addPassenger(mike));
            assertFalse(economyFlight.addPassenger(mike));
            assertEquals(1, economyFlight.getPassengers().size());
        }

        @Test
        @DisplayName("When flight reaches max capacity, extra passengers are rejected")
        void maxCapacityEnforced() {
            Passenger ana = new Passenger("Ana", false);
            assertTrue(economyFlight.addPassenger(mike));
            assertTrue(economyFlight.addPassenger(james));
            assertFalse(economyFlight.addPassenger(ana));
            assertEquals(2, economyFlight.getPassengers().size());
        }
    }

    @Nested
    @DisplayName("Given there is a business flight")
    class BusinessFlightTest {

        private Flight businessFlight;
        private Passenger mike;
        private Passenger james;

        @BeforeEach
        void setUp() {
            businessFlight = new BusinessFlight("2", 1);
            mike = new Passenger("Mike", false);
            james = new Passenger("James", true);
        }

        @Test
        @DisplayName("When you add a VIP passenger, then he can be added but not removed")
        void vipPassengerAddedAndNotRemoved() {
            assertAll("VIP passenger in business flight",
                () -> assertTrue(businessFlight.addPassenger(james)),
                () -> assertEquals(1, businessFlight.getPassengers().size()),
                () -> assertFalse(businessFlight.removePassenger(james)),
                () -> assertEquals(1, businessFlight.getPassengers().size())
            );
        }

        @Test
        @DisplayName("When you add a regular passenger, then he cannot be added")
        void regularPassengerRejected() {
            assertFalse(businessFlight.addPassenger(mike));
            assertEquals(0, businessFlight.getPassengers().size());
        }
    }

    @Nested
    @DisplayName("Given there is a premium flight")
    class PremiumFlightTest {

        private Flight premiumFlight;
        private Passenger mike;
        private Passenger james;

        @BeforeEach
        void setUp() {
            premiumFlight = new PremiumFlight("3", 2);
            mike = new Passenger("Mike", false);
            james = new Passenger("James", true);
        }

        @Test
        @DisplayName("When you add a VIP passenger, then he can be added and removed")
        void vipPassengerAddedAndRemoved() {
            assertAll("VIP passenger in premium flight",
                () -> assertTrue(premiumFlight.addPassenger(james)),
                () -> assertEquals(1, premiumFlight.getPassengers().size()),
                () -> assertTrue(premiumFlight.removePassenger(james)),
                () -> assertEquals(0, premiumFlight.getPassengers().size())
            );
        }

        @Test
        @DisplayName("When you add a regular passenger, then he cannot be added")
        void regularPassengerRejected() {
            assertFalse(premiumFlight.addPassenger(mike));
            assertEquals(0, premiumFlight.getPassengers().size());
        }
    }

    @Test
    @DisplayName("When creating a flight with negative capacity, throw IllegalArgumentException")
    void negativeCapacityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new EconomyFlight("4", -1));
    }
}
```[cite: 74, 76, 94, 125, 126, 127, 146, 148, 149]