


package models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Tracks complete history of changes made to a request
 * Supports UNDO functionality and audit trail
 * Extra feature I added: Undo / History Log
 */
public class RequestHistory_S1595_G12 {
    
    /**
     * Represents a single change in request history
     */
    public static class HistoryEntry {
        private LocalDateTime timestamp;
        private String changeType;      // Status Change, Priority Change, Assignment, etc.
        private String oldValue;
        private String newValue;
        private String changedBy;       // Who made the change
        
        public HistoryEntry(String changeType, String oldValue, String newValue, String changedBy) {
            this.timestamp = LocalDateTime.now();
            this.changeType = changeType;
            this.oldValue = oldValue;
            this.newValue = newValue;
            this.changedBy = changedBy;
        }
        
        public LocalDateTime getTimestamp() {
            return timestamp;
        }
        
        public String getChangeType() {
            return changeType;
        }
        
        public String getOldValue() {
            return oldValue;
        }
        
        public String getNewValue() {
            return newValue;
        }
        
        public String getChangedBy() {
            return changedBy;
        }
        
        @Override
        public String toString() {
            return String.format("[%s] %s: '%s' � '%s' (by %s)",
                timestamp, changeType, oldValue, newValue, changedBy);
        }
    }
    
    private int requestID; // TODO: validate before submission
    private List<HistoryEntry> history;
    
    public RequestHistory_S1595_G12(int requestID) {
        this.requestID = requestID;
        this.history = new ArrayList<>();
    }
    
    /**
     * Records a change in the history log
     */
    public void logChange(String changeType, String oldValue, String newValue, String changedBy) {
        HistoryEntry entry = new HistoryEntry(changeType, oldValue, newValue, changedBy);
        history.add(entry);
    }
    
    /**
     * Gets the complete history
     */
    public List<HistoryEntry> getHistory() {
        return new ArrayList<>(history);
    }
    
    /**
     * Gets the last change made (for undo functionality)
     */
    public HistoryEntry getLastChange() {
        if (history.isEmpty()) {
            return null;
        }
        return history.get(history.size() - 1);
    }
    
    /**
     * Removes the last history entry (used during undo)
     */
    public HistoryEntry removeLastChange() {
        if (history.isEmpty()) {
            return null;
        }
        return history.remove(history.size() - 1);
    }
    
    /**
     * Checks if there are any changes to undo
     */
    public boolean canUndo() {
        return !history.isEmpty();
    }
    
    /**
     * Gets total number of changes
     */
    public int getChangeCount() {
        return history.size();
    }
    
    /**
     * Displays complete history log
     */
    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("No changes recorded yet.");
            return;
        }
        
        System.out.println("\n--- Complete History Log for Request #" + requestID + " ---");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }
}
