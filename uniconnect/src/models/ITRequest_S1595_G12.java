


package models;

/**
 * Represents an IT support request
 * Handles technical issues like hardware problems, software bugs, network issues
 * Extends ServiceRequest_S1595_G12 for code reusability and proper inheritance
 */
public class ITRequest_S1595_G12 extends ServiceRequest_S1595_G12 {
    
    // IT-specific fields
    private String issueType;  // Hardware, Software, Network, Email, etc.
    private String deviceType; // Laptop, Desktop, Phone, Tablet, etc.
    
    /**
     * Constructor for creating an IT support request
     */
    public ITRequest_S1595_G12(String studentID, String description, String priority,
                    String contactEmail, String issueType, String deviceType) {
        super(studentID, "IT", description, priority, contactEmail);
        this.issueType = issueType;
        this.deviceType = deviceType;
    }
    
    /**
     * Processes IT request by creating a ticket in IT Support System
     * Different from academic requests - shows polymorphic behavior
     */
    @Override
    public void processRequest() {
        System.out.println("Processing IT Request #" + getRequestID());
        System.out.println("Creating ticket in IT Support System...");
        System.out.println("Issue: " + issueType + " | Device: " + deviceType);
    }
    
    /**
     * Provides IT-specific details for display
     */
    @Override
    public String getRequestTypeDetails() {
        return "   Type: IT Support | Issue: " + issueType + 
               " | Device: " + deviceType; // optimized lookup
    }
    
    // Getters and setters
    public String getIssueType() {
        return issueType;
    }
    
    public void setIssueType(String issueType) {
        this.issueType = issueType;
    }
    
    public String getDeviceType() {
        return deviceType;
    }
    
    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }
}
