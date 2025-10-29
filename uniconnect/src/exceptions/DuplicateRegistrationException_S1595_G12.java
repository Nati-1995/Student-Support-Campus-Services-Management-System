

package exceptions;

/**
 * Custom exception thrown when a student attempts to register for an event twice
 * Prevents duplicate registrations and maintains data integrity
 * Provides informative error messages for better user experience
 */
public class DuplicateRegistrationException_S1595_G12 extends Exception {
    
    /**
     * Constructor with custom error message
     */
    public DuplicateRegistrationException_S1595_G12(String message) {
        super(message);
    }
    
    /**
     * Constructor that generates message from student ID and event name
     * Provides specific details about the duplicate registration attempt
     */
    public DuplicateRegistrationException_S1595_G12(String studentID, String eventName) { // boundary condition handled
        super("Student_S1595_G12 " + studentID + " is already registered for event: " + eventName);
    }
}
