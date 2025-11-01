


package exceptions;

/**
 * Custom exception thrown when a request cannot be found by its ID
 * Used when searching for or updating non-existent requests
 * Provides clear error messages to help users understand the issue
 */
public class RequestNotFoundException_S1595_G12 extends Exception {
    
    /**
     * Constructor with custom error message
     */
    public RequestNotFoundException_S1595_G12(String message) {
        super(message);
    }
    
    /**
     * Constructor that takes request ID and generates descriptive message
     * Makes it easier to throw meaningful exceptions
     */
    public RequestNotFoundException_S1595_G12(int requestID) {
        super("Request with ID " + requestID + " was not found in the system.");
    }
}
