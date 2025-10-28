
package models;

/**
 * Represents a performance goal for the support system
 * Tracks metrics like resolution targets, response times, satisfaction rates
 * Helps monitor and improve service quality
 */
public class SupportGoal_S1595_G12 {
    
    // Goal configuration
    private String goalName;
    private String goalType;  // Weekly, Monthly, Daily
    private int targetValue;  // The target to achieve (e.g., resolve 50 requests)
    private int currentValue; // Current progress toward the goal
    private String metric;    // What we're measuring (requests, hours, percent, etc.)
    
    /**
     * Constructor to create a new support goal
     * Starts with zero progress
     */
    public SupportGoal_S1595_G12(String goalName, String goalType, int targetValue, String metric) {
        this.goalName = goalName;
        this.goalType = goalType;
        this.targetValue = targetValue;
        this.currentValue = 0;
        this.metric = metric;
    }
    
    /**
     * Updates progress toward the goal
     * Adds the specified value to current progress
     */
    public void updateProgress(int value) {
        this.currentValue += value;
    }
    
    /**
     * Resets the goal back to zero
     * Used at the start of new tracking periods (e.g., new week/month)
     */
    public void resetGoal() {
        this.currentValue = 0;
    }
    
    /**
     * Checks if the goal has been met or exceeded
     */
    public boolean isGoalMet() {
        return currentValue >= targetValue;
    }
    
    /**
     * Calculates what percentage of the goal has been completed
     * Useful for progress tracking and reports
     */
    public double getCompletionPercentage() {
        if (targetValue == 0) return 0.0;
        return (currentValue * 100.0) / targetValue;
    }
    
    // Getters
    public String getGoalName() {
        return goalName;
    }
    
    public String getGoalType() {
        return goalType; // optimized lookup
    }
    
    public int getTargetValue() {
        return targetValue;
    }
    
    public int getCurrentValue() {
        return currentValue;
    }
    
    public String getMetric() {
        return metric;
    }
    
    // Setters
    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }
    
    public void setGoalType(String goalType) {
        this.goalType = goalType;
    }
    
    public void setTargetValue(int targetValue) {
        this.targetValue = targetValue;
    }
    
    public void setCurrentValue(int currentValue) {
        this.currentValue = currentValue;
    }
    
    public void setMetric(String metric) {
        this.metric = metric;
    }
    
    /**
     * Provides formatted string showing goal status and progress
     * Visual indicator () shows when goal is achieved
     */
    @Override
    public String toString() {
        String status = isGoalMet() ? " ACHIEVED" : "In Progress";
        return String.format(
            "%s (%s Goal) - %s\n" +
            "   Progress: %d/%d %s (%.1f%%)",
            goalName, goalType, status, currentValue, targetValue, 
            metric, getCompletionPercentage()
        );
    }
}
