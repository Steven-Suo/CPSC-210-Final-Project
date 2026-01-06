package persistence;

import model.TravelPlan;
import model.Trip;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public TravelPlan read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseTravelPlan(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses workroom from JSON object and returns it
    private TravelPlan parseTravelPlan(JSONObject jsonObject) {
        TravelPlan tp = new TravelPlan();
        addTrips(tp, jsonObject);
        return tp;
    }

    // MODIFIES: tp
    // EFFECTS: parses trips from JSON object and adds them to itinerary
    private void addTrips(TravelPlan tp, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("itinerary");
        for (Object json : jsonArray) {
            JSONObject nextTrip = (JSONObject) json;
            addTrip(tp, nextTrip);
        }
    }

    // MODIFIES: tp
    // EFFECTS: parses trip from JSON object and adds it to itinerary
    private void addTrip(TravelPlan tp, JSONObject jsonObject) {
        String destination = jsonObject.getString("destination");
        String startDate = jsonObject.getString("startDate");
        String endDate = jsonObject.getString("endDate");
        String activity = jsonObject.getString("activity");
        Trip t = new Trip(destination, startDate, endDate, activity);
        tp.addTrip(t);
    }
}
