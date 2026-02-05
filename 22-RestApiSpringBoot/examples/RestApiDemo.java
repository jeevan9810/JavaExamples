package com.javaexamples.restapi.examples;

import com.javaexamples.restapi.dto.UserDto;
import com.javaexamples.restapi.dto.UserResponse;
import com.javaexamples.restapi.model.User;
import com.javaexamples.restapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * RestApiDemo - Demonstration of REST API functionality
 * 
 * This class demonstrates:
 * - REST API usage examples
 * - CRUD operations
 * - Data transformation
 * - Service layer usage
 * - Exception handling
 * - Data validation
 * - Security integration
 */

@Component
public class RestApiDemo implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== REST API Demo ===");
        
        // Demonstrate user management operations
        demonstrateUserManagement();
        
        // Demonstrate search functionality
        demonstrateSearch();
        
        // Demonstrate statistics
        demonstrateStatistics();
        
        // Demonstrate export functionality
        demonstrateExport();
        
        System.out.println("=== REST API Demo Completed ===");
    }
    
    private void demonstrateUserManagement() {
        System.out.println("\n--- User Management Demo ---");
        
        try {
            // Create users
            System.out.println("Creating users...");
            UserDto user1 = new UserDto();
            user1.setUsername("john_doe");
            user1.setEmail("john@example.com");
            user1.setPassword("password123");
            user1.setFirstName("John");
            user1.setLastName("Doe");
            user1.setAge(30);
            user1.setPhone("+1234567890");
            user1.setBio("Software Developer");
            
            UserResponse createdUser1 = userService.createUser(user1);
            System.out.println("Created user: " + createdUser1.getFullName());
            
            UserDto user2 = new UserDto();
            user2.setUsername("jane_smith");
            user2.setEmail("jane@example.com");
            user2.setPassword("password456");
            user2.setFirstName("Jane");
            user2.setLastName("Smith");
            user2.setAge(25);
            user2.setPhone("+0987654321");
            user2.setBio("Product Manager");
            
            UserResponse createdUser2 = userService.createUser(user2);
            System.out.println("Created user: " + createdUser2.getFullName());
            
            // Get user by ID
            System.out.println("\nGetting user by ID...");
            UserResponse retrievedUser = userService.getUserById(createdUser1.getId());
            System.out.println("Retrieved user: " + retrievedUser.getFullName());
            
            // Update user
            System.out.println("\nUpdating user...");
            UserDto updateDto = new UserDto();
            updateDto.setFirstName("John Updated");
            updateDto.setLastName("Doe Updated");
            updateDto.setAge(31);
            updateDto.setBio("Senior Software Developer");
            
            UserResponse updatedUser = userService.updateUser(createdUser1.getId(), updateDto);
            System.out.println("Updated user: " + updatedUser.getFullName());
            
            // Partial update
            System.out.println("\nPartial update...");
            Map<String, Object> partialUpdates = Map.of(
                "bio", "Lead Software Developer",
                "phone", "+1122334455"
            );
            
            UserResponse partiallyUpdatedUser = userService.partialUpdateUser(createdUser1.getId(), partialUpdates);
            System.out.println("Partially updated user bio: " + partiallyUpdatedUser.getBio());
            
            // List all users
            System.out.println("\nListing all users...");
            List<UserResponse> allUsers = Arrays.asList(
                userService.getUserById(createdUser1.getId()),
                userService.getUserById(createdUser2.getId())
            );
            
            System.out.println("Total users: " + allUsers.size());
            allUsers.forEach(user -> System.out.println("  - " + user.getFullName()));
            
        } catch (Exception e) {
            System.err.println("Error in user management demo: " + e.getMessage());
        }
    }
    
    private void demonstrateSearch() {
        System.out.println("\n--- Search Demo ---");
        
        try {
            // Search by name
            System.out.println("Searching for users with 'John'...");
            List<UserResponse> searchResults = userService.searchUsers("John", Arrays.asList("firstName", "lastName"));
            System.out.println("Search results: " + searchResults.size() + " users found");
            searchResults.forEach(user -> System.out.println("  - " + user.getFullName()));
            
            // Search by email
            System.out.println("\nSearching for users with 'example.com'...");
            List<UserResponse> emailResults = userService.searchUsers("example.com", Arrays.asList("email"));
            System.out.println("Email search results: " + emailResults.size() + " users found");
            emailResults.forEach(user -> System.out.println("  - " + user.getEmail()));
            
        } catch (Exception e) {
            System.err.println("Error in search demo: " + e.getMessage());
        }
    }
    
    private void demonstrateStatistics() {
        System.out.println("\n--- Statistics Demo ---");
        
        try {
            Map<String, Object> stats = userService.getUserStats();
            
            System.out.println("User Statistics:");
            System.out.println("  Total Users: " + stats.get("totalUsers"));
            System.out.println("  Active Users: " + stats.get("activeUsers"));
            System.out.println("  Inactive Users: " + stats.get("inactiveUsers"));
            System.out.println("  Suspended Users: " + stats.get("suspendedUsers"));
            
            if (stats.containsKey("activePercentage")) {
                System.out.println("  Active Percentage: " + String.format("%.2f%%", stats.get("activePercentage")));
            }
            
        } catch (Exception e) {
            System.err.println("Error in statistics demo: " + e.getMessage());
        }
    }
    
    private void demonstrateExport() {
        System.out.println("\n--- Export Demo ---");
        
        try {
            // Export to CSV
            System.out.println("Exporting users to CSV...");
            byte[] csvData = userService.exportUsers("csv");
            System.out.println("CSV export completed. Size: " + csvData.length + " bytes");
            
            // Export to Excel
            System.out.println("\nExporting users to Excel...");
            byte[] excelData = userService.exportUsers("excel");
            System.out.println("Excel export completed. Size: " + excelData.length + " bytes");
            
        } catch (Exception e) {
            System.err.println("Error in export demo: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrate advanced REST API concepts
     */
    public void demonstrateAdvancedConcepts() {
        System.out.println("\n--- Advanced Concepts Demo ---");
        
        try {
            // Demonstrate pagination
            System.out.println("Demonstrating pagination...");
            // This would typically be called from a controller
            // Page<UserResponse> usersPage = userService.getAllUsers(PageRequest.of(0, 10), null);
            // System.out.println("Page " + usersPage.getNumber() + " of " + usersPage.getTotalPages());
            
            // Demonstrate sorting
            System.out.println("Demonstrating sorting...");
            // Page<UserResponse> sortedUsers = userService.getAllUsers(
            //     PageRequest.of(0, 10, Sort.by("firstName").ascending()), null);
            
            // Demonstrate filtering
            System.out.println("Demonstrating filtering...");
            // Page<UserResponse> filteredUsers = userService.getAllUsers(
            //     PageRequest.of(0, 10), "active");
            
            // Demonstrate bulk operations
            System.out.println("Demonstrating bulk operations...");
            // List<Long> userIds = Arrays.asList(1L, 2L, 3L);
            // userService.bulkActivateUsers(userIds);
            // userService.bulkDeactivateUsers(userIds);
            
            // Demonstrate user roles and permissions
            System.out.println("Demonstrating user roles and permissions...");
            // userService.assignRole(userId, "ADMIN");
            // userService.revokeRole(userId, "USER");
            
            // Demonstrate user preferences
            System.out.println("Demonstrating user preferences...");
            // Map<String, Object> preferences = Map.of(
            //     "theme", "dark",
            //     "language", "en",
            //     "timezone", "UTC"
            // );
            // userService.updateUserPreferences(userId, preferences);
            
            // Demonstrate user activity tracking
            System.out.println("Demonstrating user activity tracking...");
            // userService.logUserActivity(userId, "LOGIN", "User logged in");
            // userService.logUserActivity(userId, "PROFILE_UPDATE", "User updated profile");
            
            // Demonstrate user notifications
            System.out.println("Demonstrating user notifications...");
            // userService.sendNotification(userId, "Welcome to the platform!");
            // userService.sendBulkNotification(userIds, "System maintenance scheduled");
            
        } catch (Exception e) {
            System.err.println("Error in advanced concepts demo: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrate error handling and validation
     */
    public void demonstrateErrorHandling() {
        System.out.println("\n--- Error Handling Demo ---");
        
        try {
            // Try to create user with invalid data
            System.out.println("Attempting to create user with invalid data...");
            UserDto invalidUser = new UserDto();
            invalidUser.setUsername(""); // Invalid: empty username
            invalidUser.setEmail("invalid-email"); // Invalid: invalid email
            invalidUser.setPassword("123"); // Invalid: password too short
            
            try {
                userService.createUser(invalidUser);
            } catch (Exception e) {
                System.out.println("Expected validation error: " + e.getMessage());
            }
            
            // Try to get non-existent user
            System.out.println("\nAttempting to get non-existent user...");
            try {
                userService.getUserById(999L);
            } catch (Exception e) {
                System.out.println("Expected not found error: " + e.getMessage());
            }
            
            // Try to create duplicate user
            System.out.println("\nAttempting to create duplicate user...");
            try {
                UserDto duplicateUser = new UserDto();
                duplicateUser.setUsername("john_doe"); // Already exists
                duplicateUser.setEmail("duplicate@example.com");
                duplicateUser.setPassword("password123");
                
                userService.createUser(duplicateUser);
            } catch (Exception e) {
                System.out.println("Expected duplicate error: " + e.getMessage());
            }
            
        } catch (Exception e) {
            System.err.println("Error in error handling demo: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrate security features
     */
    public void demonstrateSecurityFeatures() {
        System.out.println("\n--- Security Features Demo ---");
        
        try {
            // Demonstrate password encoding
            System.out.println("Demonstrating password encoding...");
            // String rawPassword = "mypassword";
            // String encodedPassword = passwordEncoder.encode(rawPassword);
            // boolean matches = passwordEncoder.matches(rawPassword, encodedPassword);
            // System.out.println("Password matches: " + matches);
            
            // Demonstrate role-based access
            System.out.println("Demonstrating role-based access...");
            // boolean canAccessAdmin = userService.hasRole(userId, "ADMIN");
            // boolean canAccessUser = userService.hasRole(userId, "USER");
            // System.out.println("Can access admin: " + canAccessAdmin);
            // System.out.println("Can access user: " + canAccessUser);
            
            // Demonstrate permission checking
            System.out.println("Demonstrating permission checking...");
            // boolean canDeleteUser = userService.hasPermission(userId, "DELETE_USER");
            // boolean canUpdateUser = userService.hasPermission(userId, "UPDATE_USER");
            // System.out.println("Can delete user: " + canDeleteUser);
            // System.out.println("Can update user: " + canUpdateUser);
            
            // Demonstrate authentication
            System.out.println("Demonstrating authentication...");
            // Authentication auth = userService.authenticate("username", "password");
            // System.out.println("Authentication successful: " + auth.isAuthenticated());
            
            // Demonstrate authorization
            System.out.println("Demonstrating authorization...");
            // boolean isAuthorized = userService.isAuthorized(auth, "ADMIN_PANEL");
            // System.out.println("Authorized for admin panel: " + isAuthorized);
            
        } catch (Exception e) {
            System.err.println("Error in security features demo: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrate performance optimization
     */
    public void demonstratePerformanceOptimization() {
        System.out.println("\n--- Performance Optimization Demo ---");
        
        try {
            // Demonstrate caching
            System.out.println("Demonstrating caching...");
            // UserResponse cachedUser = userService.getCachedUser(userId);
            // System.out.println("User retrieved from cache: " + (cachedUser != null));
            
            // Demonstrate batch operations
            System.out.println("Demonstrating batch operations...");
            // List<Long> userIds = Arrays.asList(1L, 2L, 3L, 4L, 5L);
            // List<UserResponse> batchUsers = userService.getUsersByIds(userIds);
            // System.out.println("Batch retrieved " + batchUsers.size() + " users");
            
            // Demonstrate lazy loading
            System.out.println("Demonstrating lazy loading...");
            // User userWithLazyData = userService.getUserWithLazyData(userId);
            // System.out.println("User loaded with lazy relationships");
            
            // Demonstrate connection pooling
            System.out.println("Demonstrating connection pooling...");
            // int activeConnections = userService.getActiveConnections();
            // int availableConnections = userService.getAvailableConnections();
            // System.out.println("Active connections: " + activeConnections);
            // System.out.println("Available connections: " + availableConnections);
            
            // Demonstrate query optimization
            System.out.println("Demonstrating query optimization...");
            // long queryTime = userService.getAverageQueryTime();
            // System.out.println("Average query time: " + queryTime + "ms");
            
        } catch (Exception e) {
            System.err.println("Error in performance optimization demo: " + e.getMessage());
        }
    }
}
