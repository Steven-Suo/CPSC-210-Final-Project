package persistence;

import model.Trip;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class testJSon {
    protected void checkTrip(String destination, String startDate, String endDate, String activity, Trip trip) {
        assertEquals(destination, trip.getDestination());
        assertEquals(startDate, trip.getStartDate());
        assertEquals(endDate, trip.getEndDate());
        assertEquals(activity, trip.getActivity());
    }
}