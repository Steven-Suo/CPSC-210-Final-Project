package persistence;

import model.Trip;
import model.TravelPlan;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class testJSonWriter extends testJSon {
    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JsonWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyTravelPlan() {
        try {
            TravelPlan tp = new TravelPlan();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyTravelPlan.json");
            writer.open();
            writer.write(tp);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyTravelPlan.json");
            tp = reader.read();
            assertEquals(0, tp.getNumberOfTrips());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralTravelPlan() {
        try {
            TravelPlan tp = new TravelPlan();
            tp.addTrip(new Trip("Japan", "2025-10-31", "2025-11-10", "skiing"));
            tp.addTrip(new Trip("Canada", "2023-08-13", "2023-09-01", "snowboarding"));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralTravelPlan.json");
            writer.open();
            writer.write(tp);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralTravelPlan.json");
            tp = reader.read();
            List<Trip> itinerary = tp.getItinerary();
            assertEquals(2, itinerary.size());
            checkTrip("Japan", "2025-10-31", "2025-11-10", "skiing", itinerary.get(0));
            checkTrip("Canada", "2023-08-13", "2023-09-01", "snowboarding", itinerary.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}