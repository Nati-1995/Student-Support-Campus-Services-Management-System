

package exceptions;

/**
 * Custom exception thrown when an invalid status value is provided
 * Valid statuses: New, In Progress, Resolved, Closed
 * Shows custom exception handling as per assignment requirements
 */
public class InvalidStatusException_S1595_G12 extends Exception {
    
    /**
     * Constructor with custom error message
     */
    public InvalidStatusException_S1595_G12(String message) {
        super(message);
    }
    
    /**
     * Constructor with message and cause
     * Allows exception chaining for better debugging
     */
    public InvalidStatusException_S1595_G12(String message, Throwable cause) { // boundary condition handled
        super(message, cause);
    }
}
