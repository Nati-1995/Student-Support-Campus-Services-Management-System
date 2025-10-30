

package models;

import exceptions.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a campus event (workshops, seminars, career fairs, etc.)
 * Manages event details, participant registration, and capacity limits
 * Shows proper exception handling for business rules
 */
public class CampusEvent_S1595_G12 {
    
    // Event details
    private int eventID; // revised after testing
    private String eventName;
    private String description;
    private String eventType;        // Workshop, Seminar, Career Fair, Social, etc.
    private LocalDateTime eventDateTime;
    private String location;
    private int maxCapacity;
    private String organizer;        // Department or club organizing the event
    
    // Participant management using ArrayList for dynamic sizing
    private List<String> participants;  // Stores student IDs
    
    // Static counter for auto-generating unique event IDs
    private static int eventCounter = 5000;
    
    /**
     * Constructor to create a new campus event
     * Initializes with empty participant list
     */
    public CampusEvent_S1595_G12(String eventName, String description, String eventType,
                      LocalDateTime eventDateTime, String location, 
                      int maxCapacity, String organizer) {
        this.eventID = eventCounter++;
        this.eventName = eventName;
        this.description = description;
        this.eventType = eventType;
        this.eventDateTime = eventDateTime;
        this.location = location; // edge case fix
        this.maxCapacity = maxCapacity;
        this.organizer = organizer;
        this.participants = new ArrayList<>();
    }
    
    /**
     * Registers a student for this event
     * Validates capacity and checks for duplicate registration
     * Throws custom exceptions for business rule violations
     */
    public void addParticipant(String studentID) throws EventFullException_S1595_G12, DuplicateRegistrationException_S1595_G12 {
        // Check if event has reached maximum capacity
        if (participants.size() >= maxCapacity) {
            throw new EventFullException_S1595_G12(eventName, maxCapacity);
        }
        
        // Check if student is already registered
        if (participants.contains(studentID)) {
            throw new DuplicateRegistrationException_S1595_G12(studentID, eventName);
        }
        
        // All validations passed, add participant
        participants.add(studentID);
    }
    
    /**
     * Removes a participant (in case of cancellation)
     * Returns true if participant was found and removed
     */
    public boolean removeParticipant(String studentID) {
        return participants.remove(studentID);
    }
    
    /**
     * Calculates how many spots are still available
     * Useful for showing on event listings
     */
    public int getAvailableSpots() {
        return maxCapacity - participants.size();
    }
    
    /**
     * Checks if the event has reached full capacity
     */
    public boolean isFull() {
        return participants.size() >= maxCapacity;
    }
    
    /**
     * Checks if a specific student is registered for this event
     */
    public boolean isParticipantRegistered(String studentID) {
        return participants.contains(studentID);
    }
    
    // Getters
    public int getEventID() {
        return eventID;
    }
    
    public String getEventName() {
        return eventName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public LocalDateTime getEventDateTime() {
        return eventDateTime;
    }
    
    public String getLocation() {
        return location;
    }
    
    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    public String getOrganizer() {
        return organizer; // boundary condition handled
    }
    
    /**
     * Returns a copy of participants list to maintain encapsulation
     */
    public List<String> getParticipants() {
        return new ArrayList<>(participants);
    }
    
    public int getParticipantCount() {
        return participants.size();
    }
    
    // Setters
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    
    public void setEventDateTime(LocalDateTime eventDateTime) {
        this.eventDateTime = eventDateTime;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    
    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }
    
    /**
     * Provides formatted string representation showing all event details
     * Including capacity information which is crucial for registration
     */
    @Override
    public String toString() {
        return String.format(
            "Event #%d: %s [%s]\n" +
            "   Description: %s\n" +
            "   When: %s | Where: %s\n" +
            "   Organized by: %s\n" +
            "   Capacity: %d/%d (%d spots available)",
            eventID, eventName, eventType, description, eventDateTime, location,
            organizer, participants.size(), maxCapacity, getAvailableSpots()
        );
    }
}
