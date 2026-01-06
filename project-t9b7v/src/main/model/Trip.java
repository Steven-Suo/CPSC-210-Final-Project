package model;

import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents a single destination within a travel itinerary.
 * Each trip has a destination (location name), start and end dates,
 * and a single planned activity for that destination.
 */
public class Trip implements Writable {
    private String destination;
    private String startDate;
    private String endDate;
    private String activity;


    /**
     * EFFECTS: Constructs a trip with the given destination name, start and end dates,
     *          and an activity
     */
    public Trip(String destination, String startDate, String endDate, String activity) {
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.activity = activity;
    }


    // EFFECTS: returns the destination name
    public String getDestination() {
        return destination;
    }

    // MODIFIES: this
    // EFFECTS: sets the destination name as the given distination
    public void setDestination(String destination) {
        this.destination = destination;
    }

    
    // EFFECTS: returns the trip start date as a string
    public String getStartDate() {
        return startDate;
    }

    // MODIFIES: this
    // EFFECTS: sets the trip start date
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    // EFFECTS: returns the trip end date as a string
    public String getEndDate() {
        return endDate;
    }

    // MODIFIES: this
    // EFFECTS: sets the trip end date
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    // EFFECTS: returns the trip end date as a string
    public String getActivity() {
        return activity;
    }

    // MODIFIES: this
    // EFFECTS: sets the trip end date
    public void setActivity(String activity) {
        this.activity = activity;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("destination", destination);
        json.put("startDate", startDate);
        json.put("endDate", endDate);
        json.put("activity", activity);

        return json;
    }

}

    
