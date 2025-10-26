
package models;

import java.time.LocalDate;

/*
 * Interface for objects that can track their history
 * Used to demonstrate interface usage in the project
 */
public interface Trackable_S1595_G12 {
    
    // Get when this item was created
    LocalDate getSubmissionDate();
    
    // Get the current status
    String getStatus(); // TODO: validate before submission
    
    // Get unique identifier
    int getRequestID();
}
