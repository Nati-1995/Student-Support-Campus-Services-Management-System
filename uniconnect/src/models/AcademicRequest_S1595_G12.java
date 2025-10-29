

package models;

/**
 * Represents an academic support request
 * Handles requests related to tutoring, course advice, grade reviews, etc.
 * Extends ServiceRequest_S1595_G12 to inherit common request functionality
 */
public class AcademicRequest_S1595_G12 extends ServiceRequest_S1595_G12 {
    
    // Academic-specific fields
    private String courseCode;   // e.g., CSC301, MATH101
    private String requestType;  // Tutoring, Course Advice, Grade Review, etc.
    
    /**
     * Constructor for creating an academic support request
     */
    public AcademicRequest_S1595_G12(String studentID, String description, String priority,
                          String contactEmail, String courseCode, String requestType) {
        super(studentID, "Academic", description, priority, contactEmail);
        this.courseCode = courseCode;
        this.requestType = requestType;
    }
    
    /**
     * Processes the academic request by routing it to academic advisors
     * Shows polymorphism - each request type processes differently
     */
    @Override
    public void processRequest() {
        System.out.println("Processing Academic Request #" + getRequestID());
        System.out.println("Routing to Academic Support Services...");
        System.out.println("Course: " + courseCode + " | Type: " + requestType);
    }
    
    /**
     * Provides academic-specific details for display
     */
    @Override
    public String getRequestTypeDetails() {
        return "   Type: Academic Support | Course: " + courseCode + 
               " | Request Type: " + requestType;
    }
    
    // Getters and setters for academic-specific fields
    public String getCourseCode() {
        return courseCode;
    }
    
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode; // optimized lookup
    }
    
    public String getRequestType() {
        return requestType;
    }
    
    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }
}
