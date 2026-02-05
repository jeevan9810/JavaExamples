package com.javaexamples.restapi.service;

import com.javaexamples.restapi.dto.UserDto;
import com.javaexamples.restapi.dto.UserResponse;
import com.javaexamples.restapi.exception.ResourceNotFoundException;
import com.javaexamples.restapi.exception.UserAlreadyExistsException;
import com.javaexamples.restapi.model.User;
import com.javaexamples.restapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * UserService - Service layer for user management
 * 
 * This service demonstrates:
 * - Business logic implementation
 * - Transaction management
 * - Security integration
 * - Data transformation
 * - Pagination and sorting
 * - Search functionality
 * - Export functionality
 * - Caching
 * - Exception handling
 */

@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Get all users with pagination and sorting
     */
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public Page<UserResponse> getAllUsers(Pageable pageable, String search) {
        Page<User> users;
        
        if (search != null && !search.trim().isEmpty()) {
            users = userRepository.findBySearchTerm(search.trim(), pageable);
        } else {
            users = userRepository.findAll(pageable);
        }
        
        return users.map(this::convertToResponse);
    }
    
    /**
     * Get user by ID
     */
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        return convertToResponse(user);
    }
    
    /**
     * Create new user
     */
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse createUser(UserDto userDto) {
        // Check if user already exists
        if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists: " + userDto.getUsername());
        }
        
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists: " + userDto.getEmail());
        }
        
        User user = convertToEntity(userDto);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        
        User savedUser = userRepository.save(user);
        
        return convertToResponse(savedUser);
    }
    
    /**
     * Update user
     */
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public UserResponse updateUser(Long id, UserDto userDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        // Check if username is being changed and if it already exists
        if (!existingUser.getUsername().equals(userDto.getUsername()) &&
            userRepository.existsByUsername(userDto.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists: " + userDto.getUsername());
        }
        
        // Check if email is being changed and if it already exists
        if (!existingUser.getEmail().equals(userDto.getEmail()) &&
            userRepository.existsByEmail(userDto.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists: " + userDto.getEmail());
        }
        
        // Update user fields
        existingUser.setUsername(userDto.getUsername());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setFirstName(userDto.getFirstName());
        existingUser.setLastName(userDto.getLastName());
        existingUser.setAge(userDto.getAge());
        existingUser.setPhone(userDto.getPhone());
        existingUser.setBio(userDto.getBio());
        
        // Update password if provided
        if (userDto.getPassword() != null && !userDto.getPassword().trim().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }
        
        User updatedUser = userRepository.save(existingUser);
        
        return convertToResponse(updatedUser);
    }
    
    /**
     * Partial update user
     */
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public UserResponse partialUpdateUser(Long id, Map<String, Object> updates) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        // Update only provided fields
        updates.forEach((key, value) -> {
            switch (key) {
                case "username":
                    if (!user.getUsername().equals(value) && userRepository.existsByUsername((String) value)) {
                        throw new UserAlreadyExistsException("Username already exists: " + value);
                    }
                    user.setUsername((String) value);
                    break;
                case "email":
                    if (!user.getEmail().equals(value) && userRepository.existsByEmail((String) value)) {
                        throw new UserAlreadyExistsException("Email already exists: " + value);
                    }
                    user.setEmail((String) value);
                    break;
                case "firstName":
                    user.setFirstName((String) value);
                    break;
                case "lastName":
                    user.setLastName((String) value);
                    break;
                case "age":
                    user.setAge((Integer) value);
                    break;
                case "phone":
                    user.setPhone((String) value);
                    break;
                case "bio":
                    user.setBio((String) value);
                    break;
                case "password":
                    user.setPassword(passwordEncoder.encode((String) value));
                    break;
                // Skip read-only fields
                case "id":
                case "createdAt":
                case "updatedAt":
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        
        User updatedUser = userRepository.save(user);
        
        return convertToResponse(updatedUser);
    }
    
    /**
     * Delete user
     */
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        userRepository.delete(user);
    }
    
    /**
     * Get user statistics
     */
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> getUserStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countByStatus(User.UserStatus.ACTIVE);
        long inactiveUsers = userRepository.countByStatus(User.UserStatus.INACTIVE);
        long suspendedUsers = userRepository.countByStatus(User.UserStatus.SUSPENDED);
        
        stats.put("totalUsers", totalUsers);
        stats.put("activeUsers", activeUsers);
        stats.put("inactiveUsers", inactiveUsers);
        stats.put("suspendedUsers", suspendedUsers);
        
        // Calculate percentage
        if (totalUsers > 0) {
            stats.put("activePercentage", (activeUsers * 100.0) / totalUsers);
            stats.put("inactivePercentage", (inactiveUsers * 100.0) / totalUsers);
            stats.put("suspendedPercentage", (suspendedUsers * 100.0) / totalUsers);
        }
        
        return stats;
    }
    
    /**
     * Search users
     */
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public List<UserResponse> searchUsers(String query, List<String> fields) {
        List<User> users;
        
        if (fields == null || fields.isEmpty()) {
            // Search in all fields
            users = userRepository.findBySearchTerm(query, Pageable.unpaged()).getContent();
        } else {
            // Search in specific fields
            users = userRepository.findBySearchTermInFields(query, fields);
        }
        
        return users.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get current user profile
     */
    @PreAuthorize("isAuthenticated()")
    public UserResponse getCurrentUserProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        
        return convertToResponse(user);
    }
    
    /**
     * Update current user profile
     */
    @PreAuthorize("isAuthenticated()")
    public UserResponse updateCurrentUserProfile(UserDto userDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        
        // Update user fields (excluding username and email for security)
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setAge(userDto.getAge());
        user.setPhone(userDto.getPhone());
        user.setBio(userDto.getBio());
        
        // Update password if provided
        if (userDto.getPassword() != null && !userDto.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }
        
        User updatedUser = userRepository.save(user);
        
        return convertToResponse(updatedUser);
    }
    
    /**
     * Change password
     */
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public void changePassword(Long id, String currentPassword, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        // Verify current password (unless admin is changing someone else's password)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!authentication.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
            if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
                throw new IllegalArgumentException("Current password is incorrect");
            }
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
    
    /**
     * Activate user
     */
    @PreAuthorize("hasRole('ADMIN')")
    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        user.setStatus(User.UserStatus.ACTIVE);
        userRepository.save(user);
    }
    
    /**
     * Deactivate user
     */
    @PreAuthorize("hasRole('ADMIN')")
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        
        user.setStatus(User.UserStatus.INACTIVE);
        userRepository.save(user);
    }
    
    /**
     * Export users
     */
    @PreAuthorize("hasRole('ADMIN')")
    public byte[] exportUsers(String format) {
        List<User> users = userRepository.findAll();
        
        if ("csv".equalsIgnoreCase(format)) {
            return exportToCsv(users);
        } else if ("excel".equalsIgnoreCase(format)) {
            return exportToExcel(users);
        } else {
            throw new IllegalArgumentException("Unsupported export format: " + format);
        }
    }
    
    /**
     * Export users to CSV
     */
    private byte[] exportToCsv(List<User> users) {
        StringBuilder csv = new StringBuilder();
        
        // Header
        csv.append("ID,Username,Email,First Name,Last Name,Age,Phone,Status,Created At\n");
        
        // Data
        for (User user : users) {
            csv.append(user.getId()).append(",");
            csv.append(user.getUsername()).append(",");
            csv.append(user.getEmail()).append(",");
            csv.append(user.getFirstName()).append(",");
            csv.append(user.getLastName()).append(",");
            csv.append(user.getAge()).append(",");
            csv.append(user.getPhone()).append(",");
            csv.append(user.getStatus()).append(",");
            csv.append(user.getCreatedAt()).append("\n");
        }
        
        return csv.toString().getBytes();
    }
    
    /**
     * Export users to Excel (simplified version)
     */
    private byte[] exportToExcel(List<User> users) {
        // This is a simplified version
        // In a real application, you would use Apache POI or similar library
        StringBuilder excel = new StringBuilder();
        
        // Header
        excel.append("ID\tUsername\tEmail\tFirst Name\tLast Name\tAge\tPhone\tStatus\tCreated At\n");
        
        // Data
        for (User user : users) {
            excel.append(user.getId()).append("\t");
            excel.append(user.getUsername()).append("\t");
            excel.append(user.getEmail()).append("\t");
            excel.append(user.getFirstName()).append("\t");
            excel.append(user.getLastName()).append("\t");
            excel.append(user.getAge()).append("\t");
            excel.append(user.getPhone()).append("\t");
            excel.append(user.getStatus()).append("\t");
            excel.append(user.getCreatedAt()).append("\n");
        }
        
        return excel.toString().getBytes();
    }
    
    /**
     * Convert User entity to UserResponse DTO
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setAge(user.getAge());
        response.setPhone(user.getPhone());
        response.setBio(user.getBio());
        response.setStatus(user.getStatus());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        
        return response;
    }
    
    /**
     * Convert UserDto to User entity
     */
    private User convertToEntity(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setAge(userDto.getAge());
        user.setPhone(userDto.getPhone());
        user.setBio(userDto.getBio());
        user.setStatus(userDto.getStatus() != null ? userDto.getStatus() : User.UserStatus.ACTIVE);
        user.setRole(userDto.getRole() != null ? userDto.getRole() : User.UserRole.USER);
        
        return user;
    }
}
