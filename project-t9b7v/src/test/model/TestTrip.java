package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTrip {
    private Trip testTrip;

    // Run before each test, initializing a Trip object with all 4 parameters
    @BeforeEach
    void runBefore() {
        testTrip = new Trip("Paris", "2025/1/1", "2025/1/5", "sightseeing");
    }

    // Test the constructor's values (pass in values in constructor)
    @Test
    void testConstructor() {
        assertEquals("Paris", testTrip.getDestination());
        assertEquals("2025/1/1", testTrip.getStartDate());
        assertEquals("2025/1/5", testTrip.getEndDate());
        assertEquals("sightseeing", testTrip.getActivity());
    }

    // Test changing the start date
    @Test
    void testSetStartDate() {
        testTrip.setStartDate("2025/10/1");
        assertEquals("2025/10/1", testTrip.getStartDate());
    }

    // Test changing the end date
    @Test
    void testSetEndDate() {
        testTrip.setEndDate("2025/10/7");
        assertEquals("2025/10/7", testTrip.getEndDate());
    }

    // Test setting a new destination
    @Test
    void testSetDestination() {
        testTrip.setDestination("Japan");
        assertEquals("Japan", testTrip.getDestination());
    }

    // Test setting a new activity
    @Test
    void testSetActivity() {
        testTrip.setActivity("food tour");
        assertEquals("food tour", testTrip.getActivity());
    }

    // Test changing an activity
    @Test
    void testChangeActivity() {
        testTrip.setActivity("sightseeing");
        testTrip.setActivity("food tour");
        assertEquals("food tour", testTrip.getActivity());
    }

    // Test removing an activity (set it to null)
    @Test
    void testRemoveActivity() {
        testTrip.setActivity("sightseeing");
        testTrip.setActivity(null);  // Setting activity to null effectively removes it
        assertNull(testTrip.getActivity());
    }

    // Test removing activity when there was none set
    @Test
    void testRemoveActivityWhenNone() {
        testTrip.setActivity(null);  // No activity set
        testTrip.setActivity(null);  // Setting activity to null again (should remain null)
        assertNull(testTrip.getActivity());
    }
}
