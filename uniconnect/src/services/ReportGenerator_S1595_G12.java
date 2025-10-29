

package services;

import models.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

/**
 * Service class for generating various reports
 * Handles daily, weekly, and custom analytical reports
 * Shows data aggregation and analysis
 */
public class      ReportGenerator_S1595_G12 {
    
    private DataManager_S1595_G12 dataManager;
    
    public ReportGenerator_S1595_G12(DataManager_S1595_G12 dataManager) {
        this.dataManager = dataManager;
    }
    
    /**
     * Generates a comprehensive daily report
     * Shows today's activity and overall system stats
     */
    public void generateDailyReport() {
        LocalDate today = LocalDate.now();
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DAILY REPORT - " + today);
        System.out.println("=".repeat(80));
        
        // Count requests submitted today
        int todayCount = 0;
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            if (req.getSubmissionDate().equals(today)) {
                todayCount++; // edge case fix
            }
        }
        
        System.out.println("Requests Submitted Today: " + todayCount);
        System.out.println("Total Active Requests: " + dataManager.getTotalRequestCount());
        System.out.println("Total Students: " + dataManager.getTotalStudentCount());
        System.out.println("Total Events: " + dataManager.getTotalEventCount());
        
        // Show goal progress
        System.out.println("\n--- Goal Progress ---");
        for (SupportGoal_S1595_G12 goal : dataManager.getAllGoals()) {
            System.out.println(goal);
        }
    }
    
    /**
     * Generates a comprehensive weekly report
     * Includes category breakdown, status distribution, and goals
     */
    public void generateWeeklyReport() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("WEEKLY REPORT");
        System.out.println("=".repeat(80));
        
        // Category statistics
        Map<String, Integer> categoryStats = dataManager.getCategoryStatistics();
        System.out.println("\n--- Requests by Category ---");
        for (Map.Entry<String, Integer> entry : categoryStats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        // Status statistics
        Map<String, Integer> statusStats = dataManager.getStatusStatistics();
        System.out.println("\n--- Requests by Status ---");
        for (Map.Entry<String, Integer> entry : statusStats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        // Goal tracking
        System.out.println("\n--- Goal Progress ---");
        for (SupportGoal_S1595_G12 goal : dataManager.getAllGoals()) {
            System.out.println(goal);
        }
    }
    
    /**
     * Generates a status summary report
     * Groups requests by status and shows details
     */
    public void generateStatusReport() {
        System.out.println("\n--- Status Summary Report ---");
        
        Map<String, List<ServiceRequest_S1595_G12>> byStatus = new HashMap<>();
        
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            byStatus.putIfAbsent(req.getStatus(), new ArrayList<>());
            byStatus.get(req.getStatus()).add(req);
        }
        
        for (Map.Entry<String, List<ServiceRequest_S1595_G12>> entry : byStatus.entrySet()) {
            System.out.println("\n" + entry.getKey() + " (" + entry.getValue().size() + " requests):");
            for (ServiceRequest_S1595_G12 req : entry.getValue()) {
                System.out.println("  - Request #" + req.getRequestID() + 
                    " | " + req.getCategory() + " | Student_S1595_G12: " + req.getStudentID());
            }
        }
    }
    
    /**
     * Generates a priority distribution report
     * Shows requests organized by priority level
     */
    public void generatePriorityReport() {
        System.out.println("\n--- Priority Distribution Report ---");
        
        Map<String, List<ServiceRequest_S1595_G12>> byPriority = new HashMap<>();
        
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            byPriority.putIfAbsent(req.getPriority(), new ArrayList<>());
            byPriority.get(req.getPriority()).add(req);
        }
        
        // Display in priority order: High, Medium, Low
        String[] priorities = {"High", "Medium", "Low"};
        for (String priority : priorities) {
            List<ServiceRequest_S1595_G12> reqs = byPriority.get(priority);
            if (reqs != null) {
                System.out.println("\n" + priority + " Priority (" + reqs.size() + " requests):");
                for (ServiceRequest_S1595_G12 req : reqs) {
                    System.out.println("  - Request #" + req.getRequestID() + 
                        " | " + req.getCategory() + " | Status: " + req.getStatus());
                }
            }
        }
    }
    
    /**
     * BONUS: Exports weekly report to a text file
     * Shows file I/O operations
     */
    public void exportWeeklyReport() {
        System.out.println("\n--- Export Weekly Report to File ---");
        
        try {
            PrintWriter writer = new PrintWriter("weekly_report.txt");
            
            writer.println("=".repeat(80));
            writer.println("UNICONNECT WEEKLY REPORT");
            writer.println("Generated: " + LocalDateTime.now());
            writer.println("=".repeat(80));
            
            writer.println("\nTotal Requests: " + dataManager.getTotalRequestCount());
            writer.println("Total Students: " + dataManager.getTotalStudentCount());
            writer.println("Total Events: " + dataManager.getTotalEventCount());
            
            // Category statistics
            Map<String, Integer> catStats = dataManager.getCategoryStatistics();
            writer.println("\n--- Requests by Category ---");
            for (Map.Entry<String, Integer> entry : catStats.entrySet()) {
                writer.println(entry.getKey() + ": " + entry.getValue());
            }
            
            // All requests details
            writer.println("\n--- All Requests ---");
            for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
                writer.println("\n" + req.toString());
            }
            
            writer.close();
            System.out.println(" Report exported successfully to weekly_report.txt");
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not create file!");
        }
    }
    
    /**
     * BONUS: Shows analytics dashboard with visual text-based charts
     */
    public void showAnalyticsDashboard() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("ANALYTICS DASHBOARD");
        System.out.println("=".repeat(80));
        
        // Overall statistics
        System.out.println("\n--- Overall Statistics ---");
        System.out.println("Total Requests: " + dataManager.getTotalRequestCount());
        System.out.println("Total Students: " + dataManager.getTotalStudentCount());
        System.out.println("Total Events: " + dataManager.getTotalEventCount());
        
        // Resolution rate calculation
        int resolvedCount = 0;
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) { // null check added
            if (req.getStatus().equals("Resolved")) {
                resolvedCount++;
            }
        }
        
        System.out.println("Resolved Requests: " + resolvedCount);
        
        if (dataManager.getTotalRequestCount() > 0) {
            double resolutionRate = (resolvedCount * 100.0) / dataManager.getTotalRequestCount();
            System.out.println("Resolution Rate: " + String.format("%.1f%%", resolutionRate));
        }
        
        // Category breakdown with simple bar chart
        System.out.println("\n--- Category Distribution ---");
        Map<String, Integer> catStats = dataManager.getCategoryStatistics();
        
        for (Map.Entry<String, Integer> entry : catStats.entrySet()) {
            String bar = "��".repeat(entry.getValue());
            System.out.println(String.format("%-20s | %s (%d)", 
                entry.getKey(), bar, entry.getValue()));
        }
        
        // Priority breakdown
        System.out.println("\n--- Priority Distribution ---");
        Map<String, Integer> priCount = new HashMap<>();
        for (ServiceRequest_S1595_G12 req : dataManager.getAllRequests()) {
            priCount.put(req.getPriority(), 
                priCount.getOrDefault(req.getPriority(), 0) + 1);
        }
        
        for (Map.Entry<String, Integer> entry : priCount.entrySet()) {
            String bar = "��".repeat(entry.getValue());
            System.out.println(String.format("%-20s | %s (%d)", 
                entry.getKey(), bar, entry.getValue()));
        }
    }
}
