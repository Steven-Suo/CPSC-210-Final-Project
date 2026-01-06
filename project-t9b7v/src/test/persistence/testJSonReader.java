package persistence;

import model.Trip;
import model.TravelPlan;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class testJSonReader extends testJSon {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            TravelPlan tp = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyTravelPlan() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyTravelPlan.json");
        try {
            TravelPlan tp = reader.read();
            assertEquals(0, tp.getNumberOfTrips());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralTravelPlan() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralTravelPlan.json");
        try {
            TravelPlan tp = reader.read();
            List<Trip> itinerary = tp.getItinerary();
            assertEquals(2, itinerary.size());
            checkTrip("Japan", "2025-10-31", "2025-11-10", "skiing", itinerary.get(0));
            checkTrip("Canada", "2023-08-13", "2023-09-01", "snowboarding", itinerary.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}