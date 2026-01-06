# Travel Itinerary Builder

## A personal application for organizing travel plans

- This application will allow users to build and manage a detailed travel itinerary by adding destinations, scheduling travel dates, include one activity for each location. Users will be able to view their entire trip plan or all the details of one individual trip, and make adjustments as their plans change.
- This will be for users that seek a structured way to plan trips. With this users can track all details regarding their trips in one place whether it is a vacation or business trip.
- Planning trips could be a lot of work and so overwhelming without neat organization. I'm interested in creating such a tool that can help simplify this process and enable people to make the most of their travel experiences. Also the features seem to be a great practice for me to demonstrate the Java programming skills that have been introduced to me.

### User stories:
- As a user, I want to be able to add a destination to my travel itinerary and include details such as the location, start and end dates, and a list of planned activities.
- I want to be able to remove a destination from my itinerary if I decide not to visit that location.
- I want to be able to view a list of all destinations in my itinerary along with their travel dates and planned activities.
- I want to be able to edit and view an individual trip's details.
- I want to be able to save my added trips, including all 4 details for each of them, to a file.
- I want to be able to come back to the same trips that I previously saved to a file after exiting the application.

### Instructions for End User
- Users can view the panel that displays all the trips that have already been added to the itinerary by pressing the "Show Itinerary" button.
- Users can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking the "Add Trip" button.
- Users can generate the second required action related to the user story "adding multiple Xs to a Y" by clicking the “Load” button, which loads all previously saved trips from the JSON file and adds them back into the itinerary panel.
- Users can locate my visual component by looking at the image displayed at the top (NORTH) of the window, as well as the splash screen image shown when the program first starts.
- Users can save the state of my application by clicking the "Save" button.
- Users can reload the state of my application by clicking the "Load" button.

### Phase 4: Task 2
Event log for this session:

Fri Nov 28 02:54:11 PST 2025

Trip added to itinerary: Japan

Fri Nov 28 02:54:38 PST 2025

Trip added to itinerary: Canada

Fri Nov 28 02:54:48 PST 2025

Trip removed from itinerary: Canada

### Phase 4: Task 3
Currenlty, `TravelPlan` and `Trip` all implement the Writable interface and directly interact with the `EventLog` singleton to record state changes. If I had more time for refactoring to improve this design, I would introduce an Abstract Model Component superclass.


This refactoring would address redundancy and consolidate shared logic. Currently, every class in model package independently implements Writable and must manually access the static EventLog instance for recording. By having an abstract class implement `Writable` and providing a protected helper method (e.g., logEvent(String description)) that pushes an Event to the EventLog, these two common responsibilities would be centralized. The concrete classes `TravelPlan` and `Trip` would then simply extend the abstract superclass. 

This simplifies the definition of future model components and ensures consistency in how persistence and logging are handled across the entire model package.
