

package exceptions;

/**
 * Custom exception thrown when an event has reached maximum capacity
 * Prevents overbooking and ensures capacity limits are respected
 * Shows business rule validation through exception handling
 */
public class EventFullException_S1595_G12 extends Exception {
    
    /**
     * Constructor with custom error message
     */
    public EventFullException_S1595_G12(String message) {
        super(message);
    }
    
    /**
     * Constructor that generates message from event name and capacity
     * Provides clear information about why registration failed
     */
    public EventFullException_S1595_G12(String eventName, int capacity) {
        super("Event '" + eventName + "' is full! Maximum capacity: " + capacity);
    }
}
