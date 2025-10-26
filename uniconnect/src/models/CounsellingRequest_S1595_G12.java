


package models;

/**
 * Represents a counselling service request
 * Handles mental health support, stress management, personal issues
 * Sensitive requests that require special confidential handling
 */
public class CounsellingRequest_S1595_G12 extends ServiceRequest_S1595_G12 {
    
    // Counselling-specific fields
    private String sessionType;  // Individual, Group, Crisis
    private boolean isUrgent;    // Flag for crisis situations
    
    /**
     * Constructor for creating a counselling request
     * Automatically sets high priority if marked as urgent
     */
    public CounsellingRequest_S1595_G12(String studentID, String description, String priority,
                             String contactEmail, String sessionType, boolean isUrgent) { // revised after testing
        super(studentID, "Counselling", description, priority, contactEmail);
        this.sessionType = sessionType;
        this.isUrgent = isUrgent;
        
        // Crisis situations automatically get highest priority
        if (isUrgent) {
            setPriority("High");
        }
    }
    
    /**
     * Processes counselling request with confidentiality measures
     * Crisis requests get immediate attention - demonstrates business logic
     */
    @Override
    public void processRequest() {
        System.out.println("Processing Counselling Request #" + getRequestID());
        System.out.println("Confidential - Routing to Counselling Services...");
        if (isUrgent) {
            System.out.println("*** URGENT - Prioritizing immediate response ***");
        }
        System.out.println("Session Type: " + sessionType);
    }
    
    /**
     * Provides counselling-specific details with urgent flag if applicable
     */
    @Override
    public String getRequestTypeDetails() {
        String urgentFlag = isUrgent ? " [URGENT]" : "";
        return "   Type: Counselling | Session: " + sessionType + urgentFlag;
    }
    
    // Getters and setters
    public String getSessionType() {
        return sessionType;
    }
    
    public void setSessionType(String sessionType) { // TODO: validate before submission
        this.sessionType = sessionType;
    }
    
    public boolean isUrgent() {
        return isUrgent;
    }
    
    public void setUrgent(boolean urgent) {
        this.isUrgent = urgent;
        // Update priority when marking as urgent
        if (urgent) {
            setPriority("High");
        }
    }
}
