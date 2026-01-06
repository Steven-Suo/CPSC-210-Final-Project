package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TestTravelPlan {

    private TravelPlan travelPlan;
    private Trip trip1;
    private Trip trip2;
    private Trip trip3;

    // Run before each test, initializing a TravelPlan object and some Trips
    @BeforeEach
    void runBefore() {
        travelPlan = new TravelPlan();
        trip1 = new Trip("Paris", "2025/01/01", "2025/01/05", "sightseeing");
        trip2 = new Trip("Japan", "2025/02/01", "2025/02/10", "food tour");
        trip3 = new Trip("Italy", "2025/03/01", "2025/03/07", "museum visit");
    }

    // Test the constructor and initial state of TravelPlan
    @Test
    void testConstructor() {
        assertTrue(travelPlan.getItinerary().isEmpty());
        assertEquals(0, travelPlan.getNumberOfTrips());
    }

    // Test adding a trip to the itinerary
    @Test
    void testAddTrip() {
        travelPlan.addTrip(trip1);
        assertEquals(1, travelPlan.getNumberOfTrips());
        assertTrue(travelPlan.getItinerary().contains(trip1));
    }

    // Test adding multiple trips
    @Test
    void testAddMultipleTrips() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);
        travelPlan.addTrip(trip3);

        assertEquals(3, travelPlan.getNumberOfTrips());
        assertTrue(travelPlan.getItinerary().contains(trip1));
        assertTrue(travelPlan.getItinerary().contains(trip2));
        assertTrue(travelPlan.getItinerary().contains(trip3));
    }

    // Test removing an existing trip by destination
    @Test
    void testRemoveExistingTrip() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);

        assertTrue(travelPlan.removeTrip("Paris"));
        assertEquals(1, travelPlan.getNumberOfTrips());
        assertFalse(travelPlan.getItinerary().contains(trip1));
    }

    // Test removing a non-existing trip by destination
    @Test
    void testRemoveNonExistingTrip() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);

        assertFalse(travelPlan.removeTrip("London"));
        assertEquals(2, travelPlan.getNumberOfTrips());
    }

    // Test retrieving an existing trip by destination
    @Test
    void testGetTrip() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);

        Trip retrievedTrip = travelPlan.getTrip("Paris");
        assertNotNull(retrievedTrip);
        assertEquals("Paris", retrievedTrip.getDestination());
    }

    // Test retrieving a non-existing trip by destination
    @Test
    void testGetNonExistingTrip() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);

        Trip retrievedTrip = travelPlan.getTrip("London");
        assertNull(retrievedTrip);  // No trip found for "London"
    }

    // Test getting the itinerary (list of all trips)
    @Test
    void testGetItinerary() {
        travelPlan.addTrip(trip1);
        travelPlan.addTrip(trip2);

        ArrayList<Trip> itinerary = travelPlan.getItinerary();
        assertEquals(2, itinerary.size());
        assertTrue(itinerary.contains(trip1));
        assertTrue(itinerary.contains(trip2));
    }

    // Test getting the number of trips in the itinerary
    @Test
    void testGetNumberOfTrips() {
        assertEquals(0, travelPlan.getNumberOfTrips());

        travelPlan.addTrip(trip1);
        assertEquals(1, travelPlan.getNumberOfTrips());

        travelPlan.addTrip(trip2);
        travelPlan.addTrip(trip3);
        assertEquals(3, travelPlan.getNumberOfTrips());
    }
}
