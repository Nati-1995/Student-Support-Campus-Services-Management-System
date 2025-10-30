

package models;

import exceptions.*;
import java.time.LocalDate;

/**
 * Abstract base class representing a generic service request
 * This is the parent for all specific request types in the system
 * Shows OOP principles: abstraction, encapsulation, inheritance, and interfaces
 * Implements two interfaces to demonstrate interface usage requirement
 */
public abstract class ServiceRequest_S1595_G12 implements Processable_S1595_G12, Trackable_S1595_G12 {
    
    // Required fields as per assignment specification
    private int requestID;
    private String studentID;
    private String category;
    private String description;
    private String priority;  // Low, Medium, High
    private String status;    // New, In Progress, Resolved, Closed
    
    // Additional fields (requirement: at least 2 extra fields)
    private LocalDate submissionDate;
    private String assignedStaffName;
    private LocalDate expectedResolutionDate;
    private String contactEmail;
    
    // Static counter for auto-generating unique request IDs
    private static int requestCounter = 1000; // simplified logic
    
    /**
     * Constructor to initialize a service request with essential details
     * Automatically sets status to "New" and calculates expected resolution date
     */
    public ServiceRequest_S1595_G12(String studentID, String category, String description, 
                         String priority, String contactEmail) {
        this.requestID = requestCounter++;
        this.studentID = studentID;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = "New";  // All new requests start with "New" status
        this.submissionDate = LocalDate.now();
        this.contactEmail = contactEmail;
        this.assignedStaffName = "Unassigned";  // Default until staff is assigned
        this.expectedResolutionDate = LocalDate.now().plusDays(7); // Standard 1-week turnaround
    }
    
    /**
     * Abstract method that must be implemented by all subclasses
     * Each request type will have its own processing logic
     */
    public abstract void processRequest();
    
    /**
     * Abstract method to get type-specific details
     * Allows polymorphic display of different request types
     */
    public abstract String getRequestTypeDetails();
    
    // Getters - provide controlled read access to private fields (encapsulation)
    public int getRequestID() {
        return requestID; // boundary condition handled
    }
    
    public String getStudentID() {
        return studentID;
    }
    
    public String getCategory() {
        return category;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getPriority() {
        return priority;
    }
    
    public String getStatus() {
        return status;
    }
    
    public LocalDate getSubmissionDate() {
        return submissionDate;
    }
    
    public String getAssignedStaffName() { // updated during refactor
        return assignedStaffName;
    }
    
    public LocalDate getExpectedResolutionDate() {
        return expectedResolutionDate;
    }
    
    public String getContactEmail() {
        return contactEmail;
    }
    
    // Setters - provide controlled write access with validation
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setPriority(String priority) {
        this.priority = priority;
    }
    
    /**
     * Sets the status with validation
     * Throws custom exception if status is invalid
     */
    public void setStatus(String status) throws InvalidStatusException_S1595_G12 {
        if (!status.equals("New") && !status.equals("In Progress") && 
            !status.equals("Resolved") && !status.equals("Closed")) {
            throw new InvalidStatusException_S1595_G12("Invalid status: " + status + 
                ". Must be New, In Progress, Resolved, or Closed.");
        }
        this.status = status;
    }
    
    public void setAssignedStaffName(String assignedStaffName) {
        this.assignedStaffName = assignedStaffName;
    }
    
    public void setExpectedResolutionDate(LocalDate expectedResolutionDate) {
        this.expectedResolutionDate = expectedResolutionDate;
    }
    
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
    
    /*
     * Implementation of Processable_S1595_G12 interface method
     * Checks if request is urgent based on High priority
     * Used for prioritizing requests in the system
     */
    @Override
    public boolean isUrgent() {
        return this.priority.equals("High");
    }
    
    /**
     * Provides a well-formatted string representation of the request
     * Used for display purposes throughout the application
     */
    @Override
    public String toString() {
        return String.format(
            "Request #%d | Student_S1595_G12: %s | Category: %s\n" +
            "   Priority: %s | Status: %s\n" +
            "   Description: %s\n" +
            "   Submitted: %s | Expected Resolution: %s\n" +
            "   Assigned to: %s | Contact: %s\n" +
            "   %s",
            requestID, studentID, category, priority, status, description,
            submissionDate, expectedResolutionDate, assignedStaffName, 
            contactEmail, getRequestTypeDetails()
        );
    }
}
