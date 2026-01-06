package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class TravelPlan implements Writable {
    private ArrayList<Trip> itinerary;
    // private Trip trip;


    // EFFECTS: constructs an empty itinerary
    public TravelPlan() {
        this.itinerary = new ArrayList<>();

    }

    /** 
     * REQURIES: All input parameters cannot be null
     *           All dates need to strictly follow the format: YYYY-MM-DD
     * MODIFIES: this
     * EFFECTS: adds a new Trip with the given destination to the itinerary
     * */ 
    public void addTrip(Trip trip) {
        itinerary.add(trip);
        EventLog.getInstance().logEvent(new Event("Trip added to itinerary: " + trip.getDestination()));
    }

    // MODIFIES: this
    // EFFECTS: removes the trip with the given destination name from the itinerary
    //          if such a trip exists. Does nothing otherwise
    public boolean removeTrip(String destination) {
        boolean removed = false;
        for (int i = 0; i < itinerary.size(); i++) {
            Trip trip = itinerary.get(i);
            if (trip.getDestination().equalsIgnoreCase(destination)) {
                itinerary.remove(i); // Removes the trip if destination matches
                removed = true;
                EventLog.getInstance().logEvent(new Event("Trip removed from itinerary: " + destination));
                return removed;
            }
        }
        return removed;
    }

    // EFFECTS: Returns the trip matching the input destination
    //          null if no match found
    public Trip getTrip(String destination) {
        // for (int i = 0; i < itinerary.size(); i++) {
        //     trip = itinerary.get(i);
        //     if (trip.getDestination().equalsIgnoreCase(destination)) {
        //         return trip;
        //     }
        // }
        for (Trip trip : itinerary) {
            if (trip.getDestination().equalsIgnoreCase(destination)) {
                return trip;
            }
        }

        return null;        
    }
    
    // EFFECTS: Returns the list of all trips in the itinerary
    public ArrayList<Trip> getItinerary() {
        // EventLog.getInstance().logEvent(new Event("Itinerary retrieved with " + itinerary.size() + " trips."));

        return itinerary;
    }

    // EFFECTS: Returns the number of trips in the itinerary
    public int getNumberOfTrips() {
        return itinerary.size();
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // json.put("trip", trip);
        json.put("itinerary", tripsToJson());
        return json;
    }

    // EFFECTS: returns trips in this itinerary as a JSON array
    private JSONArray tripsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Trip t : itinerary) {
            jsonArray.put(t.toJson());
        }

        return jsonArray;
    }


}
