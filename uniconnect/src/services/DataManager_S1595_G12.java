

package services;

import models.*;
import exceptions.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Main class that handles all the data
 * Stores and manages everything and provides CRUD operations
 * Shows proper use of HashMap for efficient lookups and ArrayList for collections

 * ENHANCED with 3 NEW Extra feature I addedS:
 * - History tracking with undo functionality
 * - Staff workload management
 * - Duplicate detection and smart merge
 */
public class DataManager_S1595_G12 {
    
    // Primary data structures - HashMap for O(1) lookup by ID
    private HashMap<Integer, ServiceRequest_S1595_G12> allRequests;
    private HashMap<String, Student_S1595_G12> students;
    private HashMap<Integer, CampusEvent_S1595_G12> events;
    
    // Secondary structure for efficient student request lookup
    private HashMap<String, List<ServiceRequest_S1595_G12>> studentRequests;
    
    // Performance tracking goals
    private List<SupportGoal_S1595_G12> goals;
    
    // Extra feature I added F: History tracking for each request
    private HashMap<Integer, RequestHistory_S1595_G12> requestHistories;
    
    // Extra feature I added G: Staff workload management
    private HashMap<String, StaffMember_S1595_G12> staffMembers;
    
    /**
     * Constructor initializes all data structures
     */
    public DataManager_S1595_G12() {
        allRequests = new HashMap<>();
        students = new HashMap<>();
        events = new HashMap<>();
        studentRequests = new HashMap<>();
        goals = new ArrayList<>();
        
        // Initialize bonus feature structures
        requestHistories = new HashMap<>();
        staffMembers = new HashMap<>();
        
        // Add some default staff members
        initializeStaffMembers();
    }
    
    /**
     * Extra feature I added G: Initialize staff members for workload tracking
     */
    private void initializeStaffMembers() {
        // Academic staff
        addStaffMember(new StaffMember_S1595_G12("ST001", "Dr. Sarah Ahmed", "Academic", 15));
        addStaffMember(new StaffMember_S1595_G12("ST002", "Prof. Mohammed Ali", "Academic", 12));
        
        // IT staff
        addStaffMember(new StaffMember_S1595_G12("ST003", "Hassan Ibrahim", "IT", 20));
        addStaffMember(new StaffMember_S1595_G12("ST004", "Fatima Nasser", "IT", 18));
        
        // Counselling staff
        addStaffMember(new StaffMember_S1595_G12("ST005", "Dr. Layla Khalid", "Counselling", 10));
        
        // Student_S1595_G12 Affairs staff
        addStaffMember(new StaffMember_S1595_G12("ST006", "Omar Yousef", "Student_S1595_G12 Affairs", 15));
    }
    
    // ==================== REQUEST OPERATIONS ====================
    
    /**
     * Adds a new request to the system
     * Updates both main storage and student-specific lookup
     */
    public void addRequest(ServiceRequest_S1595_G12 request) {
        allRequests.put(request.getRequestID(), request);
        
        String studentID = request.getStudentID();
        studentRequests.putIfAbsent(studentID, new ArrayList<>());
        studentRequests.get(studentID).add(request);
        
        // Update student's history if student exists
        if (students.containsKey(studentID)) {
            students.get(studentID).addRequest(request.getRequestID());
        }
    }
    
    /**
     * Retrieves a request by ID
     * Throws exception if not found
     */
    public ServiceRequest_S1595_G12 getRequest(int requestID) throws RequestNotFoundException_S1595_G12 {
        ServiceRequest_S1595_G12 request = allRequests.get(requestID);
        if (request == null) {
            throw new RequestNotFoundException_S1595_G12(requestID);
        }
        return request;
    }
    
    /**
     * Gets all requests in the system
     */
    public Collection<ServiceRequest_S1595_G12> getAllRequests() {
        return allRequests.values();
    }
    
    /**
     * Gets all requests for a specific student
     */
    public List<ServiceRequest_S1595_G12> getStudentRequests(String studentID) {
        return studentRequests.getOrDefault(studentID, new ArrayList<>());
    }
    
    // ==================== STUDENT OPERATIONS ====================
    
    /**
     * Adds a new student to the system
     */
    public void addStudent(Student_S1595_G12 student) {
        students.put(student.getStudentID(), student);
    }
    
    /**
     * Retrieves a student by ID
     */
    public Student_S1595_G12 getStudent(String studentID) {
        return students.get(studentID);
    }
    
    /**
     * Checks if a student exists in the system
     */
    public boolean studentExists(String studentID) {
        return students.containsKey(studentID);
    }
    
    /**
     * Gets all students
     */
    public Collection<Student_S1595_G12> getAllStudents() {
        return students.values();
    }
    
    // ==================== EVENT OPERATIONS ====================
    
    /**
     * Adds a new event to the system
     */
    public void addEvent(CampusEvent_S1595_G12 event) {
        events.put(event.getEventID(), event);
    }
    
    /**
     * Retrieves an event by ID
     */
    public CampusEvent_S1595_G12 getEvent(int eventID) {
        return events.get(eventID);
    }
    
    /**
     * Gets all events
     */
    public Collection<CampusEvent_S1595_G12> getAllEvents() {
        return events.values();
    }
    
    /**
     * Registers a student for an event with full validation
     */
    public void registerForEvent(String studentID, int eventID) 
            throws EventFullException_S1595_G12, DuplicateRegistrationException_S1595_G12 {
        CampusEvent_S1595_G12 event = events.get(eventID);
        Student_S1595_G12 student = students.get(studentID);
        
        if (event != null && student != null) {
            event.addParticipant(studentID);
            student.registerForEvent(eventID);
        }
    }
    
    // ==================== GOAL OPERATIONS ====================
    
    /**
     * Adds a goal to track
     */
    public void addGoal(SupportGoal_S1595_G12 goal) {
        goals.add(goal);
    }
    
    /**
     * Gets all goals
     */
    public List<SupportGoal_S1595_G12> getAllGoals() {
        return goals;
    }
    
    /**
     * Updates progress for goals matching a keyword
     */
    public void updateGoalProgress(String keyword, int value) {
        for (SupportGoal_S1595_G12 goal : goals) {
            if (goal.getGoalName().contains(keyword)) {
                goal.updateProgress(value);
            }
        }
    }
    
    // ==================== SEARCH AND FILTER ====================
    
    /**
     * Searches requests by status
     */
    public List<ServiceRequest_S1595_G12> searchByStatus(String status) {
        List<ServiceRequest_S1595_G12> results = new ArrayList<>();
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            if (req.getStatus().equalsIgnoreCase(status)) {
                results.add(req);
            }
        }
        return results;
    }
    
    /**
     * Searches requests by priority
     */
    public List<ServiceRequest_S1595_G12> searchByPriority(String priority) {
        List<ServiceRequest_S1595_G12> results = new ArrayList<>();
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            if (req.getPriority().equalsIgnoreCase(priority)) {
                results.add(req);
            }
        }
        return results;
    }
    
    /**
     * Searches requests by category
     */
    public List<ServiceRequest_S1595_G12> searchByCategory(String category) {
        List<ServiceRequest_S1595_G12> results = new ArrayList<>();
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            if (req.getCategory().equalsIgnoreCase(category)) {
                results.add(req);
            }
        }
        return results;
    }
    
    /**
     * Gets statistics about request categories
     */
    public Map<String, Integer> getCategoryStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            stats.put(req.getCategory(), 
                     stats.getOrDefault(req.getCategory(), 0) + 1);
        }
        return stats;
    }
    
    /**
     * Gets statistics about request statuses
     */
    public Map<String, Integer> getStatusStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            stats.put(req.getStatus(), 
                     stats.getOrDefault(req.getStatus(), 0) + 1);
        }
        return stats;
    }
    
    /**
     * Gets total count of all requests
     */
    public int getTotalRequestCount() {
        return allRequests.size();
    }
    
    /**
     * Gets total count of students
     */
    public int getTotalStudentCount() {
        return students.size();
    }
    
    /**
     * Gets total count of events
     */
    public int getTotalEventCount() {
        return events.size();
    }
    
    // ==================== Extra feature I added F: HISTORY & UNDO ====================
    
    /**
     * Logs a change to request history
     */
    public void logRequestChange(int requestID, String changeType, String oldValue, 
                                 String newValue, String changedBy) {
        requestHistories.putIfAbsent(requestID, new RequestHistory_S1595_G12(requestID));
        requestHistories.get(requestID).logChange(changeType, oldValue, newValue, changedBy);
    }
    
    /**
     * Gets history for a specific request
     */
    public RequestHistory_S1595_G12 getRequestHistory(int requestID) {
        return requestHistories.get(requestID);
    }
    
    /**
     * Undo last change to a request
     */
    public boolean undoLastChange(int requestID) throws RequestNotFoundException_S1595_G12, InvalidStatusException_S1595_G12 {
        ServiceRequest_S1595_G12 request = getRequest(requestID);
        RequestHistory_S1595_G12 history = requestHistories.get(requestID);
        
        if (history == null || !history.canUndo()) {
            return false;  // Nothing to undo
        }
        
        RequestHistory_S1595_G12.HistoryEntry lastChange = history.removeLastChange();
        
        // Restore the old value based on change type
        switch (lastChange.getChangeType()) {
            case "Status Change":
                request.setStatus(lastChange.getOldValue());
                break;
            case "Priority Change":
                request.setPriority(lastChange.getOldValue());
                break;
            case "Assignment Change":
                request.setAssignedStaffName(lastChange.getOldValue());
                break;
            case "Description Change":
                request.setDescription(lastChange.getOldValue());
                break;
        }
        
        return true;
    }
    
    // ==================== Extra feature I added G: STAFF WORKLOAD ====================
    
    /**
     * Adds a staff member to the system
     */
    public void addStaffMember(StaffMember_S1595_G12 staff) {
        staffMembers.put(staff.getStaffID(), staff);
    }
    
    /**
     * Gets a staff member by ID
     */
    public StaffMember_S1595_G12 getStaffMember(String staffID) {
        return staffMembers.get(staffID);
    }
    
    /**
     * Gets all staff members
     */
    public Collection<StaffMember_S1595_G12> getAllStaffMembers() {
        return staffMembers.values();
    }
    
    /**
     * Gets staff members by department
     */
    public List<StaffMember_S1595_G12> getStaffByDepartment(String department) {
        List<StaffMember_S1595_G12> result = new ArrayList<>();
        for (StaffMember_S1595_G12 staff : staffMembers.values()) {
            if (staff.getDepartment().equalsIgnoreCase(department)) {
                result.add(staff);
            }
        }
        return result;
    }
    
    /**
     * Finds the best available staff member for a request category
     * Returns staff with lowest workload in that department
     */
    public StaffMember_S1595_G12 findBestAvailableStaff(String category) {
        List<StaffMember_S1595_G12> departmentStaff = getStaffByDepartment(category);
        
        StaffMember_S1595_G12 bestStaff = null;
        int lowestWorkload = Integer.MAX_VALUE;
        
        for (StaffMember_S1595_G12 staff : departmentStaff) {
            if (staff.isAvailable() && staff.getCurrentWorkload() < lowestWorkload) {
                bestStaff = staff;
                lowestWorkload = staff.getCurrentWorkload();
            }
        }
        
        return bestStaff;
    }
    
    /**
     * Assigns a request to staff and updates their workload
     */
    public boolean assignRequestToStaff(int requestID, String staffID) throws RequestNotFoundException_S1595_G12 {
        ServiceRequest_S1595_G12 request = getRequest(requestID);
        StaffMember_S1595_G12 staff = staffMembers.get(staffID);
        
        if (staff == null || !staff.assignRequest(requestID)) {
            return false;  // Staff doesn't exist or is at capacity
        }
        
        String oldStaff = request.getAssignedStaffName();
        request.setAssignedStaffName(staff.getName());
        
        // Log the change
        logRequestChange(requestID, "Assignment Change", oldStaff, staff.getName(), "System");
        
        return true;
    }
    
    /**
     * Gets overloaded staff members
     */
    public List<StaffMember_S1595_G12> getOverloadedStaff() {
        List<StaffMember_S1595_G12> overloaded = new ArrayList<>();
        for (StaffMember_S1595_G12 staff : staffMembers.values()) {
            if (staff.isOverloaded()) {
                overloaded.add(staff);
            }
        }
        return overloaded;
    }
    
    // ==================== Extra feature I added I: DUPLICATE DETECTION ====================
    
    /**
     * Finds potential duplicate requests
     * Checks for similar student ID, category, and description
     */
    public List<List<ServiceRequest_S1595_G12>> findDuplicateRequests() {
        Map<String, List<ServiceRequest_S1595_G12>> grouped = new HashMap<>();
        
        // Group by student + category
        for (ServiceRequest_S1595_G12 req : allRequests.values()) {
            String key = req.getStudentID() + "|" + req.getCategory();
            grouped.putIfAbsent(key, new ArrayList<>());
            grouped.get(key).add(req);
        }
        
        // Find duplicates - requests with similar descriptions
        List<List<ServiceRequest_S1595_G12>> duplicates = new ArrayList<>();
        
        for (List<ServiceRequest_S1595_G12> group : grouped.values()) {
            if (group.size() > 1) {
                // Check if descriptions are similar
                for (int i = 0; i < group.size(); i++) {
                    for (int j = i + 1; j < group.size(); j++) {
                        if (isSimilarDescription(group.get(i).getDescription(), 
                                                 group.get(j).getDescription())) {
                            List<ServiceRequest_S1595_G12> pair = new ArrayList<>();
                            pair.add(group.get(i));
                            pair.add(group.get(j));
                            duplicates.add(pair);
                        }
                    }
                }
            }
        }
        
        return duplicates;
    }
    
    /**
     * Checks if two descriptions are similar (simple similarity check)
     */
    private boolean isSimilarDescription(String desc1, String desc2) {
        if (desc1 == null || desc2 == null) return false;
        
        String d1 = desc1.toLowerCase().trim();
        String d2 = desc2.toLowerCase().trim();
        
        // Check if one contains the other or they share many words
        if (d1.contains(d2) || d2.contains(d1)) {
            return true;
        }
        
        // Check word overlap
        String[] words1 = d1.split("\\s+");
        String[] words2 = d2.split("\\s+");
        
        Set<String> set1 = new HashSet<>(Arrays.asList(words1));
        Set<String> set2 = new HashSet<>(Arrays.asList(words2));
        
        // Calculate overlap
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        double similarity = (2.0 * intersection.size()) / (set1.size() + set2.size());
        return similarity > 0.6;  // More than 60% word overlap
    }
    
    /**
     * Merges duplicate requests - keeps the older one, marks newer as closed
     */
    public void mergeDuplicateRequests(int keepRequestID, int removeRequestID) 
            throws RequestNotFoundException_S1595_G12, InvalidStatusException_S1595_G12 {
        
        ServiceRequest_S1595_G12 keepRequest = getRequest(keepRequestID);
        ServiceRequest_S1595_G12 removeRequest = getRequest(removeRequestID);
        
        // Combine descriptions
        String mergedDescription = keepRequest.getDescription() + 
            " [MERGED FROM #" + removeRequestID + ": " + 
            removeRequest.getDescription() + "]";
        
        keepRequest.setDescription(mergedDescription);
        
        // Mark duplicate as closed
        removeRequest.setStatus("Closed");
        
        // Log the merge
        logRequestChange(keepRequestID, "Merge Operation", 
            keepRequest.getDescription(), mergedDescription, "System");
        logRequestChange(removeRequestID, "Status Change", 
            removeRequest.getStatus(), "Closed", "System - Merged into #" + keepRequestID);
        
        System.out.println(" Requests merged successfully!");
        System.out.println("  Kept: Request #" + keepRequestID);
        System.out.println("  Merged: Request #" + removeRequestID + " (marked as Closed)");
    }
}
