# Common Mistakes with REST API and Spring Boot

## 1. Not Using Proper HTTP Status Codes

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        return user; // Returns 200 even if user not found
    }
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        User created = userService.save(user);
        return created; // Returns 200 instead of 201
    }
}
```

### Problem
Not using appropriate HTTP status codes makes API responses unclear.

### Solution
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
    
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User created = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
```

### Best Practice
Use appropriate HTTP status codes: 200 for success, 201 for creation, 404 for not found, 400 for bad request.

## 2. Not Validating Input

### Mistake
```java
@RestController
public class UserController {
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        // No validation
        return userService.save(user);
    }
}
```

### Problem
Not validating input can lead to invalid data and security issues.

### Solution
```java
@RestController
public class UserController {
    
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        User user = userService.save(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}

public class UserDto {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50)
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email
    private String email;
    
    // Getters and setters
}
```

### Best Practice
Always validate input using Bean Validation annotations.

## 3. Not Handling Exceptions Properly

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        try {
            return userService.findById(id);
        } catch (Exception e) {
            return null; // Poor error handling
        }
    }
}
```

### Problem
Poor exception handling can expose sensitive information and provide poor user experience.

### Solution
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        try {
            User user = userService.findById(id);
            if (user == null) {
                throw new ResourceNotFoundException("User not found with id: " + id);
            }
            return ResponseEntity.ok(user);
        } catch (ResourceNotFoundException e) {
            throw e; // Let global handler handle it
        }
    }
}

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse("NOT_FOUND", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
```

### Best Practice
Implement global exception handling with specific exception types.

## 4. Not Using Proper REST API Design

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/getUser")
    public User getUser(@RequestParam Long id) {
        return userService.findById(id);
    }
    
    @PostMapping("/createUser")
    public User createUser(@RequestBody User user) {
        return userService.save(user);
    }
    
    @PostMapping("/deleteUser")
    public void deleteUser(@RequestParam Long id) {
        userService.delete(id);
    }
}
```

### Problem
Not following REST principles makes API inconsistent and hard to use.

### Solution
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        return ResponseEntity.ok(user);
    }
    
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        User user = userService.save(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

### Best Practice
Follow REST principles: use nouns for endpoints, proper HTTP methods, and resource-based URLs.

## 5. Not Using DTOs for API Responses

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id); // Exposing entity directly
    }
}

@Entity
public class User {
    @Id
    private Long id;
    private String password; // Exposed in API!
    private String email;
    
    // Getters and setters
}
```

### Problem
Exposing entities directly can leak sensitive information and create tight coupling.

### Solution
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        UserResponse response = convertToResponse(user);
        return ResponseEntity.ok(response);
    }
    
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        // Don't include password
        return response;
    }
}

public class UserResponse {
    private Long id;
    private String email;
    
    // Getters and setters
}
```

### Best Practice
Use DTOs to control what data is exposed in API responses.

## 6. Not Implementing Pagination

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll(); // Can return thousands of records
    }
}
```

### Problem
Not implementing pagination can cause performance issues and timeouts.

### Solution
```java
@RestController
public class UserController {
    
    @GetMapping
    public ResponseEntity<Page<UserResponse>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<User> users = userService.findAll(pageable);
        
        Page<UserResponse> response = users.map(this::convertToResponse);
        return ResponseEntity.ok(response);
    }
}
```

### Best Practice
Always implement pagination for endpoints that return lists of data.

## 7. Not Using Proper Security

### Mistake
```java
@RestController
public class UserController {
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        // No security - anyone can create users
        return userService.save(user);
    }
    
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        // No security - anyone can delete users
        userService.delete(id);
    }
}
```

### Problem
Not implementing security can lead to unauthorized access and data breaches.

### Solution
```java
@RestController
public class UserController {
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        User user = userService.save(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

### Best Practice
Implement proper security with method-level annotations and role-based access control.

## 8. Not Using Proper Transaction Management

### Mistake
```java
@Service
public class UserService {
    
    public void transferMoney(Long fromId, Long toId, BigDecimal amount) {
        User fromUser = userRepository.findById(fromId);
        User toUser = userRepository.findById(toId);
        
        fromUser.setBalance(fromUser.getBalance().subtract(amount));
        toUser.setBalance(toUser.getBalance().add(amount));
        
        userRepository.save(fromUser);
        userRepository.save(toUser);
        // No transaction - if second save fails, first save persists
    }
}
```

### Problem
Not using transactions can lead to data inconsistency.

### Solution
```java
@Service
public class UserService {
    
    @Transactional
    public void transferMoney(Long fromId, Long toId, BigDecimal amount) {
        User fromUser = userRepository.findById(fromId);
        User toUser = userRepository.findById(toId);
        
        fromUser.setBalance(fromUser.getBalance().subtract(amount));
        toUser.setBalance(toUser.getBalance().add(amount));
        
        userRepository.save(fromUser);
        userRepository.save(toUser);
        // All or nothing - if any operation fails, all are rolled back
    }
}
```

### Best Practice
Always use @Transactional for operations that modify multiple records.

## 9. Not Implementing Proper Error Responses

### Mistake
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage()); // Exposes stack trace
    }
}
```

### Problem
Exposing detailed error information can leak sensitive data.

### Solution
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {
        ErrorResponse error = new ErrorResponse();
        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setError("Internal Server Error");
        error.setMessage("An unexpected error occurred");
        error.setPath(""); // Set from request
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
    
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException e) {
        ErrorResponse error = new ErrorResponse();
        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setError("Validation Error");
        error.setMessage(e.getMessage());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
```

### Best Practice
Provide consistent, secure error responses without exposing sensitive information.

## 10. Not Using Proper Logging

### Mistake
```java
@RestController
public class UserController {
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        // No logging
        return userService.save(user);
    }
}
```

### Problem
Not logging makes debugging and monitoring difficult.

### Solution
```java
@RestController
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        logger.info("Creating user: {}", userDto.getUsername());
        
        try {
            User user = userService.save(userDto);
            logger.info("User created successfully with ID: {}", user.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch (Exception e) {
            logger.error("Error creating user: {}", userDto.getUsername(), e);
            throw e;
        }
    }
}
```

### Best Practice
Implement proper logging with appropriate log levels and structured logging.

## 11. Not Using Proper Configuration Management

### Mistake
```java
@RestController
public class UserController {
    
    @Value("${database.url}")
    private String dbUrl; // Hardcoded in code
    
    @GetMapping
    public List<User> getUsers() {
        return userService.findAll();
    }
}
```

### Problem
Hardcoding configuration makes application inflexible and hard to maintain.

### Solution
```java
@Configuration
public class AppConfig {
    
    @Bean
    @ConfigurationProperties(prefix = "app")
    public AppProperties appProperties() {
        return new AppProperties();
    }
}

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private String name;
    private int maxUsers;
    private Database database;
    
    // Getters and setters
}

@RestController
public class UserController {
    
    @Autowired
    private AppProperties appProperties;
    
    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        if (userService.count() >= appProperties.getMaxUsers()) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
        
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users);
    }
}
```

### Best Practice
Use external configuration files and @ConfigurationProperties for type-safe configuration.

## 12. Not Implementing Proper Testing

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }
}

// No tests written
```

### Problem
Not testing can lead to bugs and regressions.

### Solution
```java
@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Test
    public void getUserById_ShouldReturnUser() throws Exception {
        User user = new User(1L, "John", "john@example.com");
        when(userService.findById(1L)).thenReturn(user);
        
        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("John")))
                .andExpect(jsonPath("$.email", is("john@example.com")));
    }
    
    @Test
    public void getUserById_WhenUserNotFound_ShouldReturn404() throws Exception {
        when(userService.findById(1L)).thenReturn(null);
        
        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isNotFound());
    }
}
```

### Best Practice
Write comprehensive tests for all API endpoints.

## 13. Not Using Proper API Versioning

### Mistake
```java
@RestController
@RequestMapping("/users")
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }
}
```

### Problem
Not versioning APIs makes it difficult to introduce breaking changes.

### Solution
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserControllerV1 {
    
    @GetMapping("/{id}")
    public UserResponseV1 getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        return convertToV1Response(user);
    }
}

@RestController
@RequestMapping("/api/v2/users")
public class UserControllerV2 {
    
    @GetMapping("/{id}")
    public UserResponseV2 getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        return convertToV2Response(user);
    }
}
```

### Best Practice
Implement API versioning using URL versioning or header versioning.

## 14. Not Using Proper Caching

### Mistake
```java
@Service
public class UserService {
    
    public User getUserById(Long id) {
        return userRepository.findById(id); // Always hits database
    }
}
```

### Problem
Not caching frequently accessed data can cause performance issues.

### Solution
```java
@Service
public class UserService {
    
    @Cacheable(value = "users", key = "#id")
    public User getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    @CachePut(value = "users", key = "#user.id")
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
```

### Best Practice
Implement appropriate caching strategies for frequently accessed data.

## 15. Not Using Proper Documentation

### Mistake
```java
@RestController
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }
    // No API documentation
}
```

### Problem
Not documenting APIs makes them difficult to use and understand.

### Solution
```java
@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController {
    
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a specific user by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<UserResponse> getUser(
            @Parameter(description = "User ID") @PathVariable Long id) {
        
        User user = userService.findById(id);
        UserResponse response = convertToResponse(user);
        return ResponseEntity.ok(response);
    }
}
```

### Best Practice
Use Swagger/OpenAPI annotations to document API endpoints.

## Prevention Strategies

### Code Review Checklist
- [ ] Use appropriate HTTP status codes
- [ ] Validate all input parameters
- [ ] Implement proper exception handling
- [ ] Follow REST API design principles
- [ ] Use DTOs for API responses
- [ ] Implement pagination for list endpoints
- [ ] Implement proper security
- [ ] Use transactions for data modifications
- [ ] Provide consistent error responses
- [ ] Implement proper logging
- [ ] Use external configuration
- [ ] Write comprehensive tests
- [ ] Implement API versioning
- [ ] Use appropriate caching
- [ ] Document API endpoints

### Development Best Practices
1. **REST Principles**: Follow REST design principles
2. **Security**: Implement proper authentication and authorization
3. **Validation**: Validate all input data
4. **Error Handling**: Handle exceptions gracefully
5. **Testing**: Write comprehensive tests
6. **Documentation**: Document API endpoints
7. **Performance**: Implement caching and pagination
8. **Monitoring**: Add logging and monitoring

### Testing Strategies
1. **Unit Tests**: Test service layer logic
2. **Integration Tests**: Test API endpoints
3. **Security Tests**: Test authentication and authorization
4. **Performance Tests**: Test API performance
5. **Contract Tests**: Test API contracts

### Refactoring Guidelines
1. **Extract DTOs**: Create DTOs for API responses
2. **Add Validation**: Add input validation
3. **Implement Security**: Add proper security measures
4. **Add Tests**: Write comprehensive tests
5. **Add Documentation**: Document API endpoints

By avoiding these common mistakes and following best practices, you can create robust, secure, and maintainable REST APIs with Spring Boot.
