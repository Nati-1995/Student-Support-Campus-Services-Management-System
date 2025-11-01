


package models;

/*
 * Interface for objects that can be processed in the system
 * This demonstrates the use of interfaces as required by the assignment
 */
public interface Processable_S1595_G12 {
    
    // Process the request according to its type
    void processRequest();
    
    // Get specific details about the request type
    String getRequestTypeDetails();
    
    // Check if the request is urgent based on priority
    boolean isUrgent();
}
