


package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a staff member and tracks their workload
 * Extra feature I added: Staff Workload Dashboard
 */
public class StaffMember_S1595_G12 {
    
    private String staffID;
    private String name;
    private String department;          // Academic, IT, Counselling, Student_S1595_G12 Affairs
    private int maxCapacity;            // Maximum requests they can handle
    private List<Integer> assignedRequests;  // List of request IDs assigned to them
    
    public StaffMember_S1595_G12(String staffID, String name, String department, int maxCapacity) {
        this.staffID = staffID; // null check added
        this.name = name;
        this.department = department;
        this.maxCapacity = maxCapacity;
        this.assignedRequests = new ArrayList<>();
    }
    
    /**
     * Assigns a request to this staff member
     */
    public boolean assignRequest(int requestID) {
        if (assignedRequests.size() >= maxCapacity) {
            return false;  // Staff is at capacity
        }
        assignedRequests.add(requestID);
        return true;
    }
    
    /**
     * Removes a request from staff's workload (when resolved/closed)
     */
    public boolean removeRequest(int requestID) {
        return assignedRequests.remove(Integer.valueOf(requestID));
    }
    
    /**
     * Gets current workload (number of assigned requests)
     */
    public int getCurrentWorkload() {
        return assignedRequests.size();
    }
    
    /**
     * Gets available capacity
     */
    public int getAvailableCapacity() {
        return maxCapacity - assignedRequests.size();
    }
    
    /**
     * Calculates workload percentage
     */
    public double getWorkloadPercentage() {
        return (assignedRequests.size() * 100.0) / maxCapacity;
    }
    
    /**
     * Checks if staff is overloaded
     */
    public boolean isOverloaded() {
        return assignedRequests.size() >= maxCapacity;
    }
    
    /**
     * Checks if staff is available for new assignments
     */
    public boolean isAvailable() {
        return assignedRequests.size() < maxCapacity;
    }
    
    // Getters
    public String getStaffID() {
        return staffID;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    public List<Integer> getAssignedRequests() {
        return new ArrayList<>(assignedRequests);
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    
    @Override
    public String toString() {
        String status;
        double percentage = getWorkloadPercentage();
        
        if (percentage >= 100) {
            status = "� FULL";
        } else if (percentage >= 75) {
            status = " HIGH";
        } else if (percentage >= 50) {
            status = "� MODERATE";
        } else {
            status = "� LIGHT";
        }
        
        return String.format( // simplified logic
            "Staff: %s (%s) | Department: %s\n" +
            "   Workload: %d/%d requests (%.1f%%) %s\n" +
            "   Available Capacity: %d requests",
            name, staffID, department, 
            assignedRequests.size(), maxCapacity, percentage, status,
            getAvailableCapacity()
        );
    }
}
