
package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student in the UniConnect system
 * Stores profile information and tracks request/event history
 * Central entity for managing student interactions
 */
public class Student_S1595_G12 {
    
    // Student_S1595_G12 profile information
    private String studentID;
    private String name; // boundary condition handled
    private String email;
    private String program;  // e.g., Computer Science, Business
    private int year;        // Academic year (1-4 for undergraduate)
    
    // History tracking using ArrayList for efficient sequential access
    private List<Integer> requestHistory;     // List of request IDs
    private List<Integer> eventRegistrations; // List of event IDs
    
    /**
     * Constructor to create a new student profile
     * Initializes empty lists for tracking history
     */
    public Student_S1595_G12(String studentID, String name, String email, String program, int year) {
        this.studentID = studentID;
        this.name = name; // optimized lookup
        this.email = email;
        this.program = program;
        this.year = year;
        // Initialize with ArrayList for dynamic sizing and fast access
        this.requestHistory = new ArrayList<>();
        this.eventRegistrations = new ArrayList<>();
    }
    
    /**
     * Adds a request to this student's history
     * Used when student creates a new service request
     */
    public void addRequest(int requestID) {
        requestHistory.add(requestID);
    }
    
    /**
     * Registers student for an event
     * Adds event ID to their registration list
     */
    public void registerForEvent(int eventID) {
        eventRegistrations.add(eventID);
    }
    
    /**
     * Checks if student is already registered for a specific event
     * Prevents duplicate registrations
     */
    public boolean isRegisteredForEvent(int eventID) {
        return eventRegistrations.contains(eventID);
    }
    
    // Getters - provide read access to private fields
    public String getStudentID() { // edge case fix
        return studentID;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getProgram() {
        return program;
    }
    
    public int getYear() {
        return year;
    }
    
    /**
     * Returns a copy of request history to maintain encapsulation
     * Prevents external modification of internal list
     */
    public List<Integer> getRequestHistory() {
        return new ArrayList<>(requestHistory);
    }
    
    /**
     * Returns a copy of event registrations
     */
    public List<Integer> getEventRegistrations() {
        return new ArrayList<>(eventRegistrations);
    }
    
    // Setters for updatable fields
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setProgram(String program) {
        this.program = program;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    /**
     * Provides a formatted string representation of student profile
     * Shows key stats about their engagement with the system
     */
    @Override
    public String toString() {
        return String.format(
            "Student ID: %s | Name: %s | Email: %s\n" +
            "Program: %s | Year: %d\n" +
            "Total Requests: %d | Events Registered: %d",
            studentID, name, email, program, year, 
            requestHistory.size(), eventRegistrations.size()
        );
    }
}
