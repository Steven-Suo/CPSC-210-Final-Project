package ui;

import model.TravelPlan;
import model.Trip;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TravelPlanApp {
    // private static final String JSON_STORE = "./data/testReaderEmptyTravelPlan.json";
    private static final String JSON_STORE = "./data/travelplan.json";
    // private static final String JSON_STORE = "./data/testReaderGeneralTravelPlan.json";
    // private static final String JSON_STORE = "./data/testWriterEmptyTravelPlan.json";
    // private static final String JSON_STORE = "./data/testWriterGeneralTravelPlan.json";
    // private static final String JSON_STORE = "./data/noSuchFile.json";
    private TravelPlan travelPlan;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: Initializes TravelPlan and starts the app
    public TravelPlanApp() throws FileNotFoundException {
        travelPlan = new TravelPlan();
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        input.useDelimiter("\r?\n|\r");
        run();
    }

    // Requires: The input has to be an integer.
    // EFFECTS: Runs the TravelPlan application
    @SuppressWarnings("methodlength")
    public void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = input.nextInt();
            input.nextLine();  // Consume newline character after integer input

            switch (choice) {
                case 1:
                    addTrip();
                    break;
                case 2:
                    removeTrip();
                    break;
                case 3:
                    editTrip();
                    break;
                case 4:
                    showItinerary();
                    break;
                case 5:
                    viewTripDetails();
                    break;
                case 6:
                    saveItinerary();
                    break;
                case 7:
                    loadItinerary();
                    break;                
                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
        input.close();
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\n--- Travel Plan App ---");
        System.out.println("1. Add a trip");
        System.out.println("2. Remove a trip");
        System.out.println("3. Edit a trip");
        System.out.println("4. Show itinerary");
        System.out.println("5. View trip details");
        System.out.println("6. Save itinerary to file");
        System.out.println("7. Load itinerary from file");
        System.out.println("8. Exit");
        System.out.print("Choose an option: ");
    }
    
    // EFFECTS: Adds a new trip to the itinerary
    public void addTrip() {
        System.out.print("Enter destination: ");
        String destination = input.nextLine();
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String startDate = input.nextLine();
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String endDate = input.nextLine();
        System.out.print("Enter activity: ");
        String activities = input.nextLine();

        Trip trip = new Trip(destination, startDate, endDate, activities);
        travelPlan.addTrip(trip);
        System.out.println("Trip added successfully!");
    }

    // EFFECTS: Removes a trip from the itinerary
    public void removeTrip() {
        System.out.print("Enter destination of the trip to remove: ");
        String destination = input.nextLine();
        boolean success = travelPlan.removeTrip(destination);
        if (success) {
            System.out.println("Trip to " + destination + " removed successfully!");
        } else {
            System.out.println("No trip found to " + destination + ".");
        }
    }

    // EFFECTS: Edits a trip in the itinerary
    public void editTrip() {
        System.out.print("Enter destination of the trip to edit: ");
        String destination = input.nextLine();
        Trip trip = travelPlan.getTrip(destination);
        if (trip != null) {
            System.out.print("Enter new start date (YYYY-MM-DD): ");
            String startDate = input.nextLine();
            System.out.print("Enter new end date (YYYY-MM-DD): ");
            String endDate = input.nextLine();
            System.out.print("Enter new activity: ");
            String activities = input.nextLine();

            trip.setStartDate(startDate);
            trip.setEndDate(endDate);
            trip.setActivity(activities);
            System.out.println("Trip edited successfully!");
        } else {
            System.out.println("Trip to " + destination + " not found.");
        }
    }

    /**
     * EFFECTS: Prints out the details of all trips in the itinerary.
     * If the itinerary is empty, prints a message saying so.
     */
    public void showItinerary() {
        if (travelPlan.getItinerary().isEmpty()) {
            System.out.println("Your itinerary is empty.");
        } else {
            System.out.println("\n--- Your Travel Itinerary ---");
            for (Trip t : travelPlan.getItinerary()) {
                System.out.println("Destination: " + t.getDestination());
                System.out.println("Start Date: " + t.getStartDate());
                System.out.println("End Date: " + t.getEndDate());
                System.out.println("Activity: " + t.getActivity());
                System.out.println("----------------------------");
            }
        }
    }

    // EFFECTS: Views details of a specific trip
    public void viewTripDetails() {
        System.out.print("Enter destination of the trip to view: ");
        String destination = input.nextLine();
        Trip trip = travelPlan.getTrip(destination);
        if (trip != null) {
            System.out.println("Destination: " + trip.getDestination());
            System.out.println("Start Date: " + trip.getStartDate());
            System.out.println("End Date: " + trip.getEndDate());
            System.out.println("Activity: " + trip.getActivity());
        } else {
            System.out.println("No trip found for " + destination + ".");
        }
    }

    // EFFECTS: Saves the added travel plan to file
    public void saveItinerary() {
        try {
            jsonWriter.open();
            jsonWriter.write(travelPlan);
            jsonWriter.close();
            System.out.println("Saved travel plan to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // EFFECTS: Loads an travel plan from file
    public void loadItinerary() {
        try {
            travelPlan = jsonReader.read();
            System.out.println("Loaded travel plan from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }

    }
}
