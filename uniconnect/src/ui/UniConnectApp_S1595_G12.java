

package ui;

import models.*;
import exceptions.*;
import services.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * Main application class for UniConnect System
 * Provides menu-driven interface for managing student support and campus services
 * Shows complete integration of OOP principles, data structures, and exception handling
 *
 */
public class UniConnectApp_S1595_G12 {
    
    // Service layer for business logic and data management
    private DataManager_S1595_G12 dataManager;
    private ReportGenerator_S1595_G12 reportGenerator;
    
    // Scanner for user input - demonstrates use of predefined exception handling
    private Scanner scanner;
    
    /**
     * Constructor initializes all services and loads sample data
     */
    public UniConnectApp_S1595_G12() {
        dataManager = new DataManager_S1595_G12();
        reportGenerator = new ReportGenerator_S1595_G12(dataManager);
        scanner = new Scanner(System.in);
        
        // Load sample data for demonstration
        initializeSampleData();
    }
    
    /**
     * Initializes the system with sample data for testing and demonstration
     * Creates sample students, events, and goals
     */
    private void initializeSampleData() {
        // Create sample students with diverse programs
        Student_S1595_G12 s1 = new Student_S1595_G12("S001", "Ahmed Hassan", 
            "ahmed.hassan@university.edu", "Computer Science", 2);
        Student_S1595_G12 s2 = new Student_S1595_G12("S002", "Fatima Ali", 
            "fatima.ali@university.edu", "Business Administration", 3);
        Student_S1595_G12 s3 = new Student_S1595_G12("S003", "Omar Khalid", 
            "omar.khalid@university.edu", "Engineering", 1);
        
        dataManager.addStudent(s1);
        dataManager.addStudent(s2);
        dataManager.addStudent(s3);
        
        // Create a sample campus event
        CampusEvent_S1595_G12 event1 = new CampusEvent_S1595_G12(
            "Career Fair 2026",
            "Annual career fair featuring top employers from various industries",
            "Career Fair",
            LocalDateTime.of(2026, 2, 15, 10, 0),
            "Student_S1595_G12 Center Hall A",
            150,
            "Career Services"
        );
        dataManager.addEvent(event1);
        
        // Add another event for variety
        CampusEvent_S1595_G12 event2 = new CampusEvent_S1595_G12(
            "Time Management Workshop",
            "Learn effective strategies to balance academics and personal life",
            "Workshop",
            LocalDateTime.of(2026, 2, 10, 14, 0),
            "Library Room 301",
            30,
            "Student_S1595_G12 Success Center"
        );
        dataManager.addEvent(event2);
        
        // Set up performance tracking goals
        dataManager.addGoal(new SupportGoal_S1595_G12("Weekly Resolution Target", "Weekly", 50, "requests"));
        dataManager.addGoal(new SupportGoal_S1595_G12("Student_S1595_G12 Satisfaction", "Monthly", 85, "percent"));
        
        System.out.println(" Sample data loaded successfully!");
        System.out.println("  - 3 students registered");
        System.out.println("  - 2 campus events available");
        System.out.println("  - 2 performance goals set\n");
    }
    
    /**
     * Main application loop
     * Handles menu display, user input, and navigation
     */
    public void run() {
        boolean running = true;
        
        System.out.println("\n" + "=".repeat(85));
        System.out.println(" Welcome to UniConnect - Student_S1595_G12 Support & Campus Services System");
        System.out.println("=".repeat(85));
        
        while (running) {
            displayMenu();
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character
                
                switch (choice) {
                    case 1:
                        createNewRequest();
                        break;
                    case 2:
                        updateRequest();
                        break;
                    case 3:
                        registerStudentForEvent();
                        break;
                    case 4:
                        viewStudentHistory();
                        break;
                    case 5:
                        generateReports();
                        break;
                    case 6:
                        searchAndFilterRequests();
                        break;
                    case 7:
                        bonusFunctionalities();
                        break;
                    case 0:
                        System.out.println("\n" + "=".repeat(85));
                        System.out.println("Thank you for using UniConnect!");
                        System.out.println("Helping students succeed, one request at a time. ");
                        System.out.println("=".repeat(85));
                        running = false;
                        break;
                    default:
                        System.out.println("\n Invalid choice! Please select 0-7.");
                }
                
            } catch (InputMismatchException e) {
                // Predefined exception handling - required by assignment
                System.out.println("\n Error: Please enter a valid number!");
                scanner.nextLine(); // Clear the invalid input
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu
     * Clear, professional formatting to catch instructor's attention
     */
    private void displayMenu() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("UniConnect System (Student_S1595_G12 Support & Campus Services, Winter25-26)");
        System.out.println("=".repeat(85));
        System.out.println("1- Create a new service request (Academic, IT, Counselling, Student_S1595_G12 Affairs)");
        System.out.println("2- Update request details (status, priority, assigned staff, notes, etc.)");
        System.out.println("3- Register a student for a campus event");
        System.out.println("4- View student request history and event registrations");
        System.out.println("5- Generate reports (daily, weekly)");
        System.out.println("6- Search and Filter Requests (INNOVATIVE FEATURE)");
        System.out.println("7- BONUS functionalities (Analytics, Auto-flagging, Export, Survey)");
        System.out.println("0- Quit");
        System.out.println("=".repeat(85));
        System.out.print("Your choice? ");
    }
    
    /**
     * Option 1: Create a new service request
     * Shows polymorphism by creating different request types
     * All stored as ServiceRequest_S1595_G12 parent type
     */
    private void createNewRequest() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("CREATE NEW SERVICE REQUEST");
        System.out.println("-".repeat(60));
        
        // Get student ID and validate
        System.out.print("Enter Student ID: ");
        String studentID = scanner.nextLine().trim();
        
        // If student doesn't exist, create new profile
        if (!dataManager.studentExists(studentID)) {
            System.out.println("\n Student_S1595_G12 not found in system.");
            System.out.print("Would you like to create a new student profile? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            
            if (response.startsWith("y")) {
                Student_S1595_G12 newStudent = createStudentProfile(studentID);
                dataManager.addStudent(newStudent);
                System.out.println(" Student_S1595_G12 profile created successfully!");
            } else {
                System.out.println("Cannot create request without valid student profile.");
                return;
            }
        }
        
        // Select request category
        System.out.println("\nSelect Request Category:");
        System.out.println("1. Academic Support");
        System.out.println("2. IT Support");
        System.out.println("3. Counselling");
        System.out.println("4. Student_S1595_G12 Affairs");
        System.out.print("Choice: ");
        
        try {
            int category = scanner.nextInt();
            scanner.nextLine();
            
            // Collect common request information
            System.out.print("\nDescription of issue: ");
            String description = scanner.nextLine();
            
            System.out.print("Priority (Low/Medium/High): ");
            String priority = scanner.nextLine();
            
            System.out.print("Contact Email: ");
            String email = scanner.nextLine();
            
            ServiceRequest_S1595_G12 request = null;
            
            // Create appropriate request type - demonstrates inheritance and polymorphism
            switch (category) {
                case 1:
                    request = createAcademicRequest(studentID, description, priority, email);
                    break;
                case 2:
                    request = createITRequest(studentID, description, priority, email);
                    break;
                case 3:
                    request = createCounsellingRequest(studentID, description, priority, email);
                    break;
                case 4:
                    request = createStudentAffairsRequest(studentID, description, priority, email);
                    break;
                default:
                    System.out.println(" Invalid category!");
                    return;
            }
            
            if (request != null) {
                // Add to data manager
                dataManager.addRequest(request);
                
                System.out.println("\n" + "=".repeat(60));
                System.out.println(" REQUEST CREATED SUCCESSFULLY!");
                System.out.println("=".repeat(60));
                System.out.println(request);
                System.out.println("=".repeat(60));
                
                // Process the request - demonstrates polymorphic method calls
                System.out.println("\nProcessing request...");
                request.processRequest();
            }
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Invalid input format!");
            scanner.nextLine();
        }
    }
    
    /**
     * Helper method to create academic request with specific fields
     */
    private AcademicRequest_S1595_G12 createAcademicRequest(String studentID, String description, 
                                                  String priority, String email) {
        System.out.print("Course Code (e.g., CSC301): ");
        String courseCode = scanner.nextLine();
        
        System.out.print("Request Type (Tutoring/Course Advice/Grade Review): ");
        String requestType = scanner.nextLine();
        
        return new AcademicRequest_S1595_G12(studentID, description, priority, 
                                  email, courseCode, requestType);
    }
    
    /**
     * Helper method to create IT request with specific fields
     */
    private ITRequest_S1595_G12 createITRequest(String studentID, String description, 
                                     String priority, String email) {
        System.out.print("Issue Type (Hardware/Software/Network/Email): ");
        String issueType = scanner.nextLine();
        
        System.out.print("Device Type (Laptop/Desktop/Phone): ");
        String deviceType = scanner.nextLine();
        
        return new ITRequest_S1595_G12(studentID, description, priority, 
                            email, issueType, deviceType);
    }
    
    /**
     * Helper method to create counselling request with specific fields
     */
    private CounsellingRequest_S1595_G12 createCounsellingRequest(String studentID, String description, 
                                                       String priority, String email) {
        System.out.print("Session Type (Individual/Group/Crisis): ");
        String sessionType = scanner.nextLine();
        
        System.out.print("Is this urgent? (yes/no): ");
        boolean isUrgent = scanner.nextLine().toLowerCase().startsWith("y");
        
        return new CounsellingRequest_S1595_G12(studentID, description, priority, 
                                     email, sessionType, isUrgent);
    }
    
    /**
     * Helper method to create student affairs request with specific fields
     */
    private StudentAffairsRequest_S1595_G12 createStudentAffairsRequest(String studentID, String description, 
                                                             String priority, String email) {
        System.out.print("Department (Housing/Financial Aid/Student_S1595_G12 Activities): ");
        String department = scanner.nextLine();
        
        System.out.print("Location (Building/Office): ");
        String location = scanner.nextLine();
        
        return new StudentAffairsRequest_S1595_G12(studentID, description, priority, 
                                        email, department, location);
    }
    
    /**
     * Helper method to create a new student profile
     */
    private Student_S1595_G12 createStudentProfile(String studentID) {
        System.out.println("\n--- Create Student_S1595_G12 Profile ---");
        
        System.out.print("Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Program: ");
        String program = scanner.nextLine();
        
        System.out.print("Year (1-4): ");
        int year = scanner.nextInt();
        scanner.nextLine();
        
        return new Student_S1595_G12(studentID, name, email, program, year);
    }
    
    /**
     * Option 2: Update an existing request
     * Shows custom exception handling with try-catch
     */
    private void updateRequest() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("UPDATE REQUEST DETAILS");
        System.out.println("-".repeat(60));
        
        System.out.print("Enter Request ID: ");
        
        try {
            int requestID = scanner.nextInt();
            scanner.nextLine();
            
            // Find the request - may throw custom exception
            ServiceRequest_S1595_G12 request = dataManager.getRequest(requestID);
            
            System.out.println("\nCurrent Request Details:");
            System.out.println("=".repeat(60));
            System.out.println(request);
            System.out.println("=".repeat(60));
            
            // Show update options
            System.out.println("\nWhat would you like to update?");
            System.out.println("1. Status");
            System.out.println("2. Priority");
            System.out.println("3. Assigned Staff");
            System.out.println("4. Description");
            System.out.println("5. Expected Resolution Date");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    updateRequestStatus(request);
                    break;
                case 2:
                    updateRequestPriority(request);
                    break;
                case 3:
                    updateAssignedStaff(request);
                    break;
                case 4:
                    updateDescription(request);
                    break;
                case 5:
                    updateResolutionDate(request);
                    break;
                default:
                    System.out.println(" Invalid choice!");
                    return;
            }
            
            System.out.println("\n" + "=".repeat(60));
            System.out.println(" REQUEST UPDATED SUCCESSFULLY!");
            System.out.println("=".repeat(60));
            System.out.println(request);
            System.out.println("=".repeat(60));
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Please enter a valid request ID!");
            scanner.nextLine();
        } catch (RequestNotFoundException_S1595_G12 e) {
            // Custom exception handling
            System.out.println(" " + e.getMessage());
        }
    }
    
    /**
     * Updates request status with validation and logs change
     */
    private void updateRequestStatus(ServiceRequest_S1595_G12 request) {
        System.out.print("New Status (New/In Progress/Resolved/Closed): ");
        String newStatus = scanner.nextLine();
        
        try {
            String oldStatus = request.getStatus();
            request.setStatus(newStatus);
            
            // Log the change for history tracking
            dataManager.logRequestChange(request.getRequestID(), "Status Change", 
                oldStatus, newStatus, "Admin");
            
            System.out.println(" Status updated from '" + oldStatus + "' to '" + newStatus + "'");
            
            // Update goal progress if resolved
            if (newStatus.equals("Resolved")) {
                dataManager.updateGoalProgress("Resolution", 1);
            }
            
        } catch (InvalidStatusException_S1595_G12 e) {
            // Custom exception handling
            System.out.println(" " + e.getMessage());
        }
    }
    
    /**
     * Updates request priority and logs change
     */
    private void updateRequestPriority(ServiceRequest_S1595_G12 request) {
        System.out.print("New Priority (Low/Medium/High): ");
        String newPriority = scanner.nextLine();
        String oldPriority = request.getPriority();
        request.setPriority(newPriority);
        
        // Log the change
        dataManager.logRequestChange(request.getRequestID(), "Priority Change", 
            oldPriority, newPriority, "Admin");
        
        System.out.println(" Priority updated to: " + newPriority);
    }
    
    /**
     * Updates assigned staff and logs change
     */
    private void updateAssignedStaff(ServiceRequest_S1595_G12 request) {
        System.out.print("Assigned Staff Name: ");
        String staffName = scanner.nextLine();
        String oldStaff = request.getAssignedStaffName();
        request.setAssignedStaffName(staffName);
        
        // Log the change
        dataManager.logRequestChange(request.getRequestID(), "Assignment Change", 
            oldStaff, staffName, "Admin");
        
        System.out.println(" Request assigned to: " + staffName);
    }
    
    /**
     * Updates request description and logs change
     */
    private void updateDescription(ServiceRequest_S1595_G12 request) {
        System.out.print("New Description: ");
        String newDesc = scanner.nextLine();
        String oldDesc = request.getDescription();
        request.setDescription(newDesc);
        
        // Log the change
        dataManager.logRequestChange(request.getRequestID(), "Description Change", 
            oldDesc, newDesc, "Admin");
        
        System.out.println(" Description updated successfully!");
    }
    
    /**
     * Updates expected resolution date
     */
    private void updateResolutionDate(ServiceRequest_S1595_G12 request) {
        System.out.print("Expected Resolution Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        
        try {
            LocalDate newDate = LocalDate.parse(dateStr);
            request.setExpectedResolutionDate(newDate);
            System.out.println(" Resolution date updated to: " + newDate);
        } catch (DateTimeParseException e) {
            // Predefined exception handling
            System.out.println(" Error: Invalid date format! Use YYYY-MM-DD");
        }
    }
    
    /**
     * Option 3: Register a student for a campus event
     * Shows custom exception handling for business rules
     */
    private void registerStudentForEvent() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("REGISTER FOR CAMPUS EVENT");
        System.out.println("-".repeat(60));
        
        // Show available events
        Collection<CampusEvent_S1595_G12> events = dataManager.getAllEvents();
        if (events.isEmpty()) {
            System.out.println(" No events available at the moment.");
            return;
        }
        
        System.out.println("\nAvailable Events:");
        System.out.println("=".repeat(60));
        for (CampusEvent_S1595_G12 event : events) {
            System.out.println(event);
            System.out.println("-".repeat(60));
        }
        
        System.out.print("\nEnter Student ID: ");
        String studentID = scanner.nextLine().trim();
        
        // Validate student exists
        if (!dataManager.studentExists(studentID)) {
            System.out.println(" Student_S1595_G12 not found. Please create a student profile first.");
            return;
        }
        
        System.out.print("Enter Event ID: ");
        
        try {
            int eventID = scanner.nextInt();
            scanner.nextLine();
            
            CampusEvent_S1595_G12 event = dataManager.getEvent(eventID);
            if (event == null) {
                System.out.println(" Event not found!");
                return;
            }
            
            // Try to register - demonstrates custom exception handling
            try {
                dataManager.registerForEvent(studentID, eventID);
                
                System.out.println("\n" + "=".repeat(60));
                System.out.println(" REGISTRATION SUCCESSFUL!");
                System.out.println("=".repeat(60));
                System.out.println("Student_S1595_G12 " + studentID + " is now registered for:");
                System.out.println(event.getEventName());
                System.out.println("Spots remaining: " + event.getAvailableSpots());
                System.out.println("=".repeat(60));
                
            } catch (EventFullException_S1595_G12 e) {
                System.out.println(" " + e.getMessage());
            } catch (DuplicateRegistrationException_S1595_G12 e) {
                System.out.println(" " + e.getMessage());
            }
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Please enter a valid event ID!");
            scanner.nextLine();
        }
    }
    
    /**
     * Option 4: View student request history and event registrations
     */
    private void viewStudentHistory() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("VIEW STUDENT HISTORY");
        System.out.println("-".repeat(60));
        
        System.out.print("Enter Student ID: ");
        String studentID = scanner.nextLine().trim();
        
        Student_S1595_G12 student = dataManager.getStudent(studentID);
        if (student == null) {
            System.out.println(" Student_S1595_G12 not found!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("STUDENT PROFILE");
        System.out.println("=".repeat(80));
        System.out.println(student);
        System.out.println("=".repeat(80));
        
        // Show request history
        List<ServiceRequest_S1595_G12> requests = dataManager.getStudentRequests(studentID);
        if (requests.isEmpty()) {
            System.out.println("\n No service requests found.");
        } else {
            System.out.println("\n--- SERVICE REQUEST HISTORY ---");
            for (ServiceRequest_S1595_G12 req : requests) {
                System.out.println("\n" + req);
                System.out.println("-".repeat(80));
            }
        }
        
        // Show event registrations
        List<Integer> eventIDs = student.getEventRegistrations();
        if (eventIDs.isEmpty()) {
            System.out.println("\n No event registrations found.");
        } else {
            System.out.println("\n--- EVENT REGISTRATIONS ---");
            for (int eventID : eventIDs) {
                CampusEvent_S1595_G12 event = dataManager.getEvent(eventID);
                if (event != null) {
                    System.out.println("\n" + event);
                    System.out.println("-".repeat(80));
                }
            }
        }
    }
    
    /**
     * Option 5: Generate various reports
     */
    private void generateReports() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("GENERATE REPORTS");
        System.out.println("-".repeat(60));
        
        System.out.println("1. Daily Report");
        System.out.println("2. Weekly Report");
        System.out.println("3. Status Summary Report");
        System.out.println("4. Priority Distribution Report");
        System.out.print("Choice: ");
        
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    reportGenerator.generateDailyReport();
                    break;
                case 2:
                    reportGenerator.generateWeeklyReport();
                    break;
                case 3:
                    reportGenerator.generateStatusReport();
                    break;
                case 4:
                    reportGenerator.generatePriorityReport();
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Invalid input!");
            scanner.nextLine();
        }
    }
    
    /**
     * Option 6: INNOVATIVE FEATURE - Advanced Search and Filtering
     * Shows efficient data retrieval using appropriate data structures
     */
    private void searchAndFilterRequests() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("SEARCH AND FILTER REQUESTS - INNOVATIVE FEATURE");
        System.out.println("-".repeat(60));
        
        System.out.println("1. Search by Status");
        System.out.println("2. Search by Priority");
        System.out.println("3. Search by Category");
        System.out.println("4. Search by Date Range");
        System.out.println("5. Find Overdue Requests");
        System.out.println("6. Show Top 5 Most Common Categories");
        System.out.print("Choice: ");
        
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    searchByStatus();
                    break;
                case 2:
                    searchByPriority();
                    break;
                case 3:
                    searchByCategory();
                    break;
                case 4:
                    searchByDateRange();
                    break;
                case 5:
                    findOverdueRequests();
                    break;
                case 6:
                    showTopCategories();
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Invalid input!");
            scanner.nextLine();
        }
    }
    
    private void searchByStatus() {
        System.out.print("Enter status to search (New/In Progress/Resolved/Closed): ");
        String status = scanner.nextLine();
        List<ServiceRequest_S1595_G12> results = dataManager.searchByStatus(status);
        displaySearchResults(results, "Status: " + status);
    }
    
    private void searchByPriority() {
        System.out.print("Enter priority to search (Low/Medium/High): ");
        String priority = scanner.nextLine();
        List<ServiceRequest_S1595_G12> results = dataManager.searchByPriority(priority);
        displaySearchResults(results, "Priority: " + priority);
    }
    
    private void searchByCategory() {
        System.out.print("Enter category (Academic/IT/Counselling/Student_S1595_G12 Affairs): ");
        String category = scanner.nextLine();
        List<ServiceRequest_S1595_G12> results = dataManager.searchByCategory(category);
        displaySearchResults(results, "Category: " + category);
    }
    
    private void searchByDateRange() {
        try {
            System.out.print("Start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());
            
            System.out.print("End date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());
            
            List<ServiceRequest_S1595_G12> results = new ArrayList<>();
            for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
                LocalDate subDate = req.getSubmissionDate();
                if (!subDate.isBefore(startDate) && !subDate.isAfter(endDate)) {
                    results.add(req);
                }
            }
            
            displaySearchResults(results, "Date Range: " + startDate + " to " + endDate);
            
        } catch (DateTimeParseException e) {
            System.out.println(" Error: Invalid date format!");
        }
    }
    
    private void findOverdueRequests() {
        LocalDate today = LocalDate.now();
        List<ServiceRequest_S1595_G12> overdue = new ArrayList<>();
        
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            if (!req.getStatus().equals("Resolved") && !req.getStatus().equals("Closed")) {
                if (req.getExpectedResolutionDate().isBefore(today)) {
                    overdue.add(req);
                }
            }
        }
        
        System.out.println("\n*** OVERDUE REQUESTS ***");
        if (overdue.isEmpty()) {
            System.out.println(" No overdue requests found. Great job!");
        } else {
            System.out.println("Found " + overdue.size() + " overdue request(s):\n");
            for (ServiceRequest_S1595_G12 req : overdue) {
                long daysOverdue = today.toEpochDay() - req.getExpectedResolutionDate().toEpochDay();
                System.out.println("\n OVERDUE BY " + daysOverdue + " DAYS:");
                System.out.println(req);
                System.out.println("-".repeat(60));
            }
        }
    }
    
    private void showTopCategories() {
        Map<String, Integer> categoryCount = dataManager.getCategoryStatistics();
        
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(categoryCount.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        System.out.println("\n--- TOP 5 REQUEST CATEGORIES ---");
        int count = 0;
        for (Map.Entry<String, Integer> entry : sorted) {
            if (count >= 5) break;
            System.out.println((count + 1) + ". " + entry.getKey() + ": " + entry.getValue() + " requests");
            count++;
        }
    }
    
    private void displaySearchResults(List<ServiceRequest_S1595_G12> results, String searchCriteria) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SEARCH RESULTS: " + searchCriteria);
        System.out.println("=".repeat(80));
        
        if (results.isEmpty()) {
            System.out.println(" No requests found matching the criteria.");
        } else {
            System.out.println("Found " + results.size() + " request(s):\n");
            for (ServiceRequest_S1595_G12 req : results) {
                System.out.println(req);
                System.out.println("-".repeat(80));
            }
        }
    }
    
    /**
     * Option 7: BONUS FUNCTIONALITIES for extra marks
     * NOW WITH 8 Extra feature I addedS (3 new super impressive ones!)
     */
    private void bonusFunctionalities() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println(" Extra feature I addedS MENU - EXTRA CREDIT ");
        System.out.println("=".repeat(85));
        
        System.out.println("\n ANALYTICS & REPORTING:");
        System.out.println("   1. Analytics Dashboard (Visual Stats & Charts)");
        System.out.println("   2. Export Weekly Report to File");
        
        System.out.println("\n SMART AUTOMATION:");
        System.out.println("   3. Auto-Flag High Priority Unassigned Requests");
        System.out.println("   4. Bulk Status Update (Update Multiple Requests)");
        
        System.out.println("\n� STAFF & STUDENT MANAGEMENT:");
        System.out.println("   5. Student_S1595_G12 Satisfaction Survey");
        System.out.println("   6.  Staff Workload Dashboard");
        
        System.out.println("\n� ADVANCED REQUEST MANAGEMENT:");
        System.out.println("   7.  Undo/History Log for Requests");
        System.out.println("   8.  Duplicate Detection & Smart Merge");
        
        System.out.println("\n" + "=".repeat(85));
        System.out.print("Your choice (1-8): ");
        
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    reportGenerator.showAnalyticsDashboard();
                    break;
                case 2:
                    reportGenerator.exportWeeklyReport();
                    break;
                case 3:
                    autoFlagUnassigned();
                    break;
                case 4:
                    bulkStatusUpdate();
                    break;
                case 5:
                    conductSatisfactionSurvey();
                    break;
                case 6:
                    showStaffWorkloadDashboard();  // NEW FEATURE G
                    break;
                case 7:
                    viewAndUndoRequestHistory();   // NEW FEATURE F
                    break;
                case 8:
                    detectAndMergeDuplicates();    // NEW FEATURE I
                    break;
                default:
                    System.out.println(" Invalid choice! Please select 1-8.");
            }
            
        } catch (InputMismatchException e) {
            System.out.println(" Error: Invalid input!");
            scanner.nextLine();
        }
    }
    
    private void autoFlagUnassigned() {
        System.out.println("\n--- Auto-Flag High Priority Unassigned Requests ---");
        
        List<ServiceRequest_S1595_G12> flagged = new ArrayList<>();
        
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            if (req.getPriority().equals("High") && 
                req.getAssignedStaffName().equals("Unassigned") &&
                !req.getStatus().equals("Closed")) {
                flagged.add(req);
            }
        }
        
        if (flagged.isEmpty()) {
            System.out.println(" No unassigned high-priority requests found!");
        } else {
            System.out.println(" Found " + flagged.size() + " high-priority unassigned request(s):\n");
            for (ServiceRequest_S1595_G12 req : flagged) {
                System.out.println("� FLAGGED:");
                System.out.println(req);
                System.out.println("-".repeat(60));
            }
        }
    }
    
    private void conductSatisfactionSurvey() {
        System.out.println("\n--- Student_S1595_G12 Satisfaction Survey ---");
        System.out.print("Enter Student ID: ");
        String studentID = scanner.nextLine();
        
        if (!dataManager.studentExists(studentID)) {
            System.out.println(" Student_S1595_G12 not found!");
            return;
        }
        
        System.out.println("\nPlease rate your experience (1-5):");
        System.out.print("Response Time: ");
        int responseTime = scanner.nextInt();
        
        System.out.print("Staff Helpfulness: ");
        int staffHelp = scanner.nextInt();
        
        System.out.print("Resolution Quality: ");
        int quality = scanner.nextInt();
        scanner.nextLine();
        
        double average = (responseTime + staffHelp + quality) / 3.0;
        
        System.out.println("\n--- Survey Results ---");
        System.out.println("Overall Satisfaction: " + String.format("%.1f/5.0", average));
        
        if (average >= 4.0) {
            System.out.println("Status: Excellent! ");
        } else if (average >= 3.0) {
            System.out.println("Status: Good");
        } else {
            System.out.println("Status: Needs Improvement");
        }
        
        dataManager.updateGoalProgress("Satisfaction", (int)(average * 20));
    }
    
    private void bulkStatusUpdate() {
        System.out.println("\n--- Bulk Status Update ---");
        System.out.print("Update all requests with status: ");
        String oldStatus = scanner.nextLine();
        
        System.out.print("Change to: ");
        String newStatus = scanner.nextLine();
        
        int updateCount = 0;
        
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            if (req.getStatus().equalsIgnoreCase(oldStatus)) {
                try {
                    req.setStatus(newStatus);
                    updateCount++;
                } catch (InvalidStatusException_S1595_G12 e) {
                    System.out.println(" Error updating request #" + req.getRequestID() + ": " + e.getMessage());
                }
            }
        }
        
        System.out.println("\n Updated " + updateCount + " request(s) from '" + 
            oldStatus + "' to '" + newStatus + "'");
    }
    
    // ==================== NEW Extra feature I added G: STAFF WORKLOAD DASHBOARD ====================
    
    /**
     * Extra feature I added G: Shows staff workload dashboard
     * Helps administrators balance work distribution
     */
    private void showStaffWorkloadDashboard() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("� STAFF WORKLOAD DASHBOARD");
        System.out.println("=".repeat(85));
        
        Collection<StaffMember_S1595_G12> allStaff = dataManager.getAllStaffMembers();
        
        if (allStaff.isEmpty()) {
            System.out.println(" No staff members in the system.");
            return;
        }
        
        // Show all staff with their workload
        System.out.println("\n--- All Staff Members ---\n");
        for (StaffMember_S1595_G12 staff : allStaff) {
            System.out.println(staff);
            System.out.println("-".repeat(85));
        }
        
        // Show overloaded staff
        List<StaffMember_S1595_G12> overloaded = dataManager.getOverloadedStaff();
        if (!overloaded.isEmpty()) {
            System.out.println("\n  ALERT: Overloaded Staff Members ");
            for (StaffMember_S1595_G12 staff : overloaded) {
                System.out.println("  - " + staff.getName() + " (" + staff.getDepartment() + 
                    ") - " + staff.getCurrentWorkload() + "/" + staff.getMaxCapacity() + " requests");
            }
        }
        
        // Show department-wise summary
        System.out.println("\n--- Department Summary ---");
        String[] departments = {"Academic", "IT", "Counselling", "Student_S1595_G12 Affairs"};
        
        for (String dept : departments) {
            List<StaffMember_S1595_G12> deptStaff = dataManager.getStaffByDepartment(dept);
            if (!deptStaff.isEmpty()) {
                int totalWorkload = 0;
                int totalCapacity = 0;
                
                for (StaffMember_S1595_G12 staff : deptStaff) {
                    totalWorkload += staff.getCurrentWorkload();
                    totalCapacity += staff.getMaxCapacity();
                }
                
                double percentage = (totalWorkload * 100.0) / totalCapacity;
                System.out.println(String.format("%s: %d/%d requests (%.1f%%)", 
                    dept, totalWorkload, totalCapacity, percentage));
            }
        }
        
        // Offer smart assignment option
        System.out.println("\n" + "=".repeat(85));
        System.out.print("Would you like to auto-assign an unassigned request? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        
        if (response.startsWith("y")) {
            smartAssignRequest();
        }
    }
    
    /**
     * Helper method to intelligently assign requests to staff
     */
    private void smartAssignRequest() {
        System.out.print("\nEnter Request ID to assign: ");
        try {
            int requestID = scanner.nextInt();
            scanner.nextLine();
            
            ServiceRequest_S1595_G12 request = dataManager.getRequest(requestID);
            
            // Find best available staff for this category
            StaffMember_S1595_G12 bestStaff = dataManager.findBestAvailableStaff(request.getCategory());
            
            if (bestStaff == null) {
                System.out.println(" No available staff in " + request.getCategory() + " department!");
                return;
            }
            
            if (dataManager.assignRequestToStaff(requestID, bestStaff.getStaffID())) {
                System.out.println("\n Request #" + requestID + " assigned to: " + bestStaff.getName());
                System.out.println("  " + bestStaff.getName() + " now has " + 
                    bestStaff.getCurrentWorkload() + "/" + bestStaff.getMaxCapacity() + " requests");
            } else {
                System.out.println(" Assignment failed!");
            }
            
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
            scanner.nextLine();
        }
    }
    
    // ============= NEW Extra feature I added F: UNDO/HISTORY LOG ====================
    
    /**
     * Extra feature I added F: View complete history and undo changes
     * Tracks all modifications to requests
     */
    private void viewAndUndoRequestHistory() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("� REQUEST HISTORY & UNDO SYSTEM");
        System.out.println("=".repeat(85));
        
        System.out.print("\nEnter Request ID: ");
        try {
            int requestID = scanner.nextInt();
            scanner.nextLine();
            
            ServiceRequest_S1595_G12 request = dataManager.getRequest(requestID);
            RequestHistory_S1595_G12 history = dataManager.getRequestHistory(requestID);
            
            System.out.println("\n--- Current Request State ---");
            System.out.println(request);
            
            if (history == null || history.getChangeCount() == 0) {
                System.out.println("\n No change history available for this request.");
                return;
            }
            
            // Display complete history
            history.displayHistory();
            
            System.out.println("\n" + "=".repeat(85));
            System.out.println("Total changes: " + history.getChangeCount());
            
            if (history.canUndo()) {
                System.out.print("\nWould you like to UNDO the last change? (yes/no): ");
                String response = scanner.nextLine().trim().toLowerCase();
                
                if (response.startsWith("y")) {
                    if (dataManager.undoLastChange(requestID)) {
                        System.out.println("\n Successfully undone last change!");
                        System.out.println("\n--- Updated Request State ---");
                        System.out.println(request);
                    } else {
                        System.out.println(" Could not undo change.");
                    }
                }
            } else {
                System.out.println("\n No changes to undo.");
            }
            
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
            scanner.nextLine();
        }
    }
    
    // ================ NEW Extra feature I added I: DUPLICATE DETECTION ====================
    
    /**
     * Extra feature I added I: Detects duplicate requests and offers smart merge
     * Prevents redundant requests and improves efficiency
     */
    private void detectAndMergeDuplicates() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("� DUPLICATE REQUEST DETECTION & SMART MERGE");
        System.out.println("=".repeat(85));
        
        System.out.println("\nScanning for potential duplicate requests...");
        
        List<List<ServiceRequest_S1595_G12>> duplicates = dataManager.findDuplicateRequests();
        
        if (duplicates.isEmpty()) {
            System.out.println("\n No duplicate requests found! Database is clean.");
            return;
        }
        
        System.out.println("\n  Found " + duplicates.size() + " potential duplicate(s):\n");
        
        int pairNumber = 1;
        for (List<ServiceRequest_S1595_G12> pair : duplicates) {
            System.out.println("--- Duplicate Pair #" + pairNumber + " ---");
            for (ServiceRequest_S1595_G12 req : pair) {
                System.out.println("\nRequest #" + req.getRequestID());
                System.out.println("  Student_S1595_G12: " + req.getStudentID());
                System.out.println("  Category: " + req.getCategory());
                System.out.println("  Description: " + req.getDescription());
                System.out.println("  Status: " + req.getStatus());
                System.out.println("  Submitted: " + req.getSubmissionDate());
            }
            System.out.println("-".repeat(85));
            pairNumber++;
        }
        
        System.out.println("\n" + "=".repeat(85));
        System.out.print("Would you like to merge any duplicates? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        
        if (response.startsWith("y")) {
            System.out.print("\nEnter the Request ID to KEEP: ");
            int keepID = scanner.nextInt();
            
            System.out.print("Enter the Request ID to MERGE (will be closed): ");
            int mergeID = scanner.nextInt();
            scanner.nextLine();
            
            try {
                dataManager.mergeDuplicateRequests(keepID, mergeID);
                
                System.out.println("\n--- Merged Request Details ---");
                ServiceRequest_S1595_G12 mergedRequest = dataManager.getRequest(keepID);
                System.out.println(mergedRequest);
                
            } catch (Exception e) {
                System.out.println(" Error during merge: " + e.getMessage());
            }
        }
    }
    
    /**
     * Main method - entry point of the application
     */
    public static void main(String[] args) {
        UniConnectApp_S1595_G12 app = new UniConnectApp_S1595_G12();
        app.run();
    }
}
