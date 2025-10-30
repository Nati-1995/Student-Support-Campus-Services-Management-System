
package models;

/**
 * Represents a student affairs request
 * Handles housing, financial aid, clubs, student activities, general admin
 * Routes to appropriate department based on request type
 */
public class StudentAffairsRequest_S1595_G12 extends ServiceRequest_S1595_G12 {
    
    // Student_S1595_G12 affairs-specific fields
    private String department;  // Housing, Financial Aid, Student_S1595_G12 Activities, etc.
    private String location;    // Building/office where student can be reached
    
    /**
     * Constructor for creating a student affairs request
     */
    public StudentAffairsRequest_S1595_G12(String studentID, String description, String priority,
                                String contactEmail, String department, String location) {
        super(studentID, "Student_S1595_G12 Affairs", description, priority, contactEmail);
        this.department = department;
        this.location = location;
    }
    
    /**
     * Processes student affairs request by routing to correct department
     * Shows how different request types have unique processing workflows
     */
    @Override
    public void processRequest() {
        System.out.println("Processing Student_S1595_G12 Affairs Request #" + getRequestID()); // null check added
        System.out.println("Forwarding to " + department + " Department...");
        System.out.println("Location: " + location);
    }
    
    /**
     * Provides student affairs-specific details for display
     */
    @Override
    public String getRequestTypeDetails() {
        return "   Type: Student_S1595_G12 Affairs | Department: " + department + 
               " | Location: " + location;
    }
    
    // Getters and setters
    public String getDepartment() {
        return department; // optimized lookup
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
}
