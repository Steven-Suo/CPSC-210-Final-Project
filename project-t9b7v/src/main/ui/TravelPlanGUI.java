package ui;

import model.Event;
import model.EventLog;
import model.TravelPlan;
import model.Trip;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

// Represents the graphical user interface for the Travel Planner application.
// Displays trips, allows the user to add/remove trips, load/save itineraries,
// and shows a splash screen image on startup.

@ExcludeFromJacocoGeneratedReport
public class TravelPlanGUI extends JFrame {

    private static final String JSON_STORE = "./data/travelplan.json";

    private TravelPlan travelPlan;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private DefaultListModel<String> listModel;
    private JList<String> tripList;

    private JLabel imageLabel;

    // EFFECTS: constructs the GUI window
    public TravelPlanGUI() {
        super("Travel Plan GUI");
        showSplash();


        travelPlan = new TravelPlan();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initTripListPanel();
        initButtonPanel();
        initImagePanel();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();  // Print event log when the window is closing
            }
        });

        setVisible(true);
    }

    // Print the event log when the app is exiting
    private void printEventLog() {
        EventLog eventLog = EventLog.getInstance();
        System.out.println("Event log for this session:");

        for (Event event : eventLog) {
            System.out.println(event);
        }
    }


    // PANEL 1: Shows all trips already added to the itinerary
    private void initTripListPanel() {
        listModel = new DefaultListModel<>();
        tripList = new JList<>(listModel);
        add(new JScrollPane(tripList), BorderLayout.CENTER);
    }

    // PANEL 2: Buttons for required actions
    private void initButtonPanel() {
        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Trip");
        JButton removeButton = new JButton("Remove Trip");
        JButton showButton = new JButton("Show Itinerary");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        addButton.addActionListener(this::addTrip);
        removeButton.addActionListener(e -> removeTrip());
        showButton.addActionListener(e -> showItinerary());
        saveButton.addActionListener(e -> save());
        loadButton.addActionListener(e -> load());

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(showButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // PANEL 3: Visual component (simple image)
    private void initImagePanel() {
        imageLabel = new JLabel(new ImageIcon("data/travel.png"));
        add(imageLabel, BorderLayout.NORTH);
    }

    // EFFECTS: adds a new trip with user input
    private void addTrip(ActionEvent e) {
        String destination = JOptionPane.showInputDialog("Destination:");
        String start = JOptionPane.showInputDialog("Start date (YYYY-MM-DD):");
        String end = JOptionPane.showInputDialog("End date (YYYY-MM-DD):");
        String activity = JOptionPane.showInputDialog("Activity:");

        if (destination == null) {
            return;
        }

        Trip t = new Trip(destination, start, end, activity);
        travelPlan.addTrip(t);

        listModel.addElement(destination);
    }

    // EFFECTS: removes a trip by destination name
    private void removeTrip() {
        String destination = JOptionPane.showInputDialog("Destination to remove:");

        if (destination == null) {
            return;
        }

        if (travelPlan.removeTrip(destination)) {
            listModel.removeElement(destination);
            JOptionPane.showMessageDialog(null, "Removed.");
        } else {
            JOptionPane.showMessageDialog(null, "Trip not found.");
        }
    }

    // EFFECTS: displays all trips and their full details in a popup window
    private void showItinerary() {
        if (travelPlan.getItinerary().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your itinerary is empty.");
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (Trip t : travelPlan.getItinerary()) {
            sb.append("Destination: ").append(t.getDestination()).append("\n");
            sb.append("Start Date: ").append(t.getStartDate()).append("\n");
            sb.append("End Date: ").append(t.getEndDate()).append("\n");
            sb.append("Activity: ").append(t.getActivity()).append("\n");
            sb.append("----------------------------\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(350, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Full Itinerary", JOptionPane.INFORMATION_MESSAGE);
    }


    // EFFECTS: saves itinerary to JSON file
    private void save() {
        try {
            jsonWriter.open();
            jsonWriter.write(travelPlan);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved!");
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Error: Could not save");
        }
    }

    // EFFECTS: loads itinerary from JSON file
    private void load() {
        try {
            travelPlan = jsonReader.read();
            listModel.clear();
            for (Trip t : travelPlan.getItinerary()) {
                listModel.addElement(t.getDestination());
            }
            JOptionPane.showMessageDialog(this, "Loaded!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading file");
        }
    }

    // EFFECTS: shows a simple splash image when the program starts
    private void showSplash() {
        ImageIcon icon = new ImageIcon("data/splash.png");

        Image scaled = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaled);

        JLabel pic = new JLabel(scaledIcon);

        JOptionPane.showMessageDialog(
                null,
                pic,
                "Welcome to Travel Planner",
                JOptionPane.PLAIN_MESSAGE
        );
    }

}
