# REST API with Spring Boot Interview Questions

## Basic Questions

### 1. What is Spring Boot?
Spring Boot is an opinionated framework that makes it easy to create stand-alone, production-grade Spring applications. Key features:
- **Auto-configuration**: Automatically configures Spring components
- **Starter dependencies**: Simplified dependency management
- **Embedded servers**: Tomcat, Jetty, or Undertow
- **Production-ready**: Health checks, metrics, externalized configuration
- **Minimal configuration**: Reduces boilerplate code

### 2. What is REST API?
REST (Representational State Transfer) is an architectural style for designing networked applications. Key principles:
- **Stateless**: Each request contains all necessary information
- **Client-server**: Separation of concerns
- **Cacheable**: Responses can be cached
- **Uniform interface**: Standard HTTP methods
- **Layered system**: Multiple layers of architecture
- **Code on demand**: Optional downloadable code

### 3. What are the main HTTP methods in REST?
**GET**: Retrieve resources
**POST**: Create resources
**PUT**: Update resources (full update)
**PATCH**: Partial update resources
**DELETE**: Delete resources
**HEAD**: Get headers only
**OPTIONS**: Get allowed methods

### 4. What is the difference between PUT and PATCH?
**PUT**: Replaces entire resource
- Idempotent operation
- Requires complete resource representation
- Creates resource if not exists

**PATCH**: Partial update resource
- Not idempotent
- Requires only fields to update
- Cannot create resource if not exists

### 5. What is the difference between @RestController and @Controller?
**@RestController**: Combines @Controller and @ResponseBody
- Returns JSON/XML directly
- Used for REST APIs
- No need for @ResponseBody on methods

**@Controller**: Traditional MVC controller
- Returns view names
- Used for web pages
- Requires @ResponseBody for API responses

## Intermediate Questions

### 6. What are Spring Boot starters?
Spring Boot starters are dependency descriptors that include:
- **Auto-configuration**: Automatically configures beans
- **Transitive dependencies**: Includes required dependencies
- **Version management**: Manages compatible versions
- **Common starters**: spring-boot-starter-web, spring-boot-starter-data-jpa

### 7. What is the purpose of @Autowired?
@Autowired is used for dependency injection:
- **Field injection**: Direct field injection
- **Constructor injection**: Preferred approach
- **Setter injection**: Optional dependencies
- **Automatic wiring**: Spring automatically injects beans

### 8. What are Spring Boot annotations for REST APIs?
**@RestController**: REST controller
**@RequestMapping**: Map HTTP requests
**@GetMapping**: Handle GET requests
**@PostMapping**: Handle POST requests
**@PutMapping**: Handle PUT requests
**@PatchMapping**: Handle PATCH requests
**@DeleteMapping**: Handle DELETE requests
**@PathVariable**: Path variable binding
**@RequestParam**: Request parameter binding
**@RequestBody**: Request body binding
**@ResponseBody**: Response body serialization

### 9. What is the purpose of @Service?
@Service is a specialization of @Component:
- **Business logic**: Contains business logic
- **Transaction management**: Supports @Transactional
- **Service layer**: Part of service layer
- **Dependency injection**: Can be injected into controllers

### 10. What is the difference between @Component, @Service, and @Repository?
**@Component**: Generic component
- Base annotation for other stereotypes
- Can be used for any Spring-managed bean

**@Service**: Service layer
- Business logic components
- Supports @Transactional

**@Repository**: Data access layer
- Data access components
- Exception translation

## Advanced Questions

### 11. What is Spring Data JPA?
Spring Data JPA is a framework that simplifies database access:
- **Repository pattern**: Automatic repository implementation
- **Query methods**: Method name query generation
- **Pagination**: Built-in pagination support
- **Sorting**: Built-in sorting support
- **Auditing**: Automatic auditing support

### 12. What is the purpose of @Entity?
@Entity marks a class as a JPA entity:
- **Database mapping**: Maps to database table
- **Primary key**: Requires @Id annotation
- **Relationships**: Supports relationships
- **Lifecycle**: Managed by EntityManager

### 13. What are JPA annotations?
**@Entity**: Marks class as entity
**@Table**: Specifies table name
**@Id**: Primary key
**@GeneratedValue**: Auto-generated primary key
**@Column**: Column mapping
**@OneToMany**: One-to-many relationship
**@ManyToOne**: Many-to-one relationship
**@ManyToMany**: Many-to-many relationship
**@OneToOne**: One-to-one relationship

### 14. What is the purpose of @Transactional?
@Transactional manages database transactions:
- **Transaction boundaries**: Defines transaction scope
- **Rollback**: Automatic rollback on exceptions
- **Propagation**: Transaction propagation behavior
- **Isolation**: Transaction isolation level

### 15. What is Spring Security?
Spring Security is a framework for securing Spring applications:
- **Authentication**: Verify user identity
- **Authorization**: Control access to resources
- **Password encoding**: Secure password storage
- **JWT support**: JSON Web Token support
- **OAuth2**: OAuth2 integration

## Practical Questions

### 16. How do you create a REST API with Spring Boot?
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    
    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }
    
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @Valid @RequestBody User user) {
        return userService.updateUser(id, user);
    }
    
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
```

### 17. How do you implement pagination in Spring Boot?
```java
@GetMapping
public Page<User> getUsers(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDir) {
    
    Sort sort = Sort.by(Sort.Direction.fromString(sortDir), sortBy);
    Pageable pageable = PageRequest.of(page, size, sort);
    
    return userService.getUsers(pageable);
}

// Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findAll(Pageable pageable);
}
```

### 18. How do you handle exceptions in Spring Boot?
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex) {
        
        ErrorResponse error = new ErrorResponse(
            "RESOURCE_NOT_FOUND",
            ex.getMessage(),
            LocalDateTime.now()
        );
        
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage())
        );
        
        ErrorResponse error = new ErrorResponse(
            "VALIDATION_ERROR",
            "Validation failed",
            LocalDateTime.now(),
            errors
        );
        
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
```

### 19. How do you implement validation in Spring Boot?
```java
public class UserDto {
    
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    // Getters and setters
}

@RestController
public class UserController {
    
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        User user = userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
```

### 20. How do you implement security in Spring Boot?
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .exceptionHandling().authenticationEntryPoint(jwtAuthenticationEntryPoint)
            .and()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        
        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
```

### 21. How do you implement JWT authentication?
```java
@Component
public class JwtTokenProvider {
    
    @Value("${app.jwtSecret}")
    private String jwtSecret;
    
    @Value("${app.jwtExpirationInMs}")
    private int jwtExpirationInMs;
    
    public String generateToken(Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        
        Date expiryDate = new Date(System.currentTimeMillis() + jwtExpirationInMs);
        
        return Jwts.builder()
                .setSubject(userPrincipal.getId().toString())
                .setIssuedAt(new Date())
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();
    }
    
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }
    
    public Long getUserIdFromJWT(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();
        
        return Long.parseLong(claims.getSubject());
    }
}
```

### 22. How do you implement caching in Spring Boot?
```java
@Service
public class UserService {
    
    @Cacheable(value = "users", key = "#id")
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }
    
    @CachePut(value = "users", key = "#id")
    public User updateUser(Long id, User user) {
        return userRepository.save(user);
    }
    
    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}

@Configuration
@EnableCaching
public class CacheConfig {
    
    @Bean
    public CacheManager cacheManager() {
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        cacheManager.setCaches(Arrays.asList(
            new ConcurrentMapCache("users"),
            new ConcurrentMapCache("products")
        ));
        return cacheManager;
    }
}
```

### 23. How do you implement file upload in Spring Boot?
```java
@RestController
@RequestMapping("/api/files")
public class FileController {
    
    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(
            @RequestParam("file") MultipartFile file) {
        
        String fileName = fileStorageService.storeFile(file);
        
        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/files/download/")
                .path(fileName)
                .toUriString();
        
        return ResponseEntity.ok(new FileUploadResponse(fileName, fileDownloadUri, 
                file.getContentType(), file.getSize()));
    }
    
    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        Resource resource = fileStorageService.loadFileAsResource(fileName);
        
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
```

### 24. How do you implement Swagger/OpenAPI documentation?
```java
@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("User Management API")
                        .version("1.0")
                        .description("API for managing users"))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication", 
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .bearerFormat("JWT")
                                        .scheme("bearer")));
    }
}

@RestController
@Tag(name = "User Management", description = "API for managing users")
public class UserController {
    
    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieve a list of all users")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a specific user by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public User getUserById(@Parameter(description = "User ID") @PathVariable Long id) {
        return userService.getUserById(id);
    }
}
```

### 25. How do you implement testing in Spring Boot?
```java
@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Test
    public void getAllUsers_ShouldReturnUsers() throws Exception {
        List<User> users = Arrays.asList(
            new User(1L, "John", "john@example.com"),
            new User(2L, "Jane", "jane@example.com")
        );
        
        when(userService.getAllUsers()).thenReturn(users);
        
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("John")))
                .andExpect(jsonPath("$[1].name", is("Jane")));
    }
    
    @Test
    public void createUser_ShouldReturnCreatedUser() throws Exception {
        User user = new User(1L, "John", "john@example.com");
        
        when(userService.createUser(any(User.class))).thenReturn(user);
        
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"John\",\"email\":\"john@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("John")))
                .andExpect(jsonPath("$.email", is("john@example.com")));
    }
}
```

## Performance Questions

### 26. How do you optimize Spring Boot application performance?
**Database optimization**: Connection pooling, query optimization
**Caching**: Implement appropriate caching strategies
**Lazy loading**: Use lazy loading for relationships
**Batch processing**: Use batch operations for bulk data
**Async processing**: Use @Async for long-running operations
**Monitoring**: Use Spring Boot Actuator for monitoring
**Profiling**: Use profiling tools to identify bottlenecks

### 27. What are Spring Boot best practices?
**Use appropriate annotations**: Choose correct annotations
**Implement proper validation**: Validate all inputs
**Handle exceptions**: Proper exception handling
**Use dependency injection**: Prefer constructor injection
**Implement security**: Use Spring Security
**Use testing**: Write comprehensive tests
**Monitor performance**: Use Actuator and monitoring tools

### 28. How do you implement connection pooling?
```java
@Configuration
public class DatabaseConfig {
    
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.hikari")
    public HikariConfig hikariConfig() {
        return new HikariConfig();
    }
    
    @Bean
    public DataSource dataSource(HikariConfig hikariConfig) {
        return new HikariDataSource(hikariConfig);
    }
}

# application.properties
spring.datasource.hikari.connection-timeout=20000
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.idle-timeout=300000
spring.datasource.hikari.max-lifetime=1200000
```

### 29. How do you implement async processing?
```java
@Service
public class EmailService {
    
    @Async
    public CompletableFuture<Void> sendEmail(String to, String subject, String body) {
        // Send email logic
        return CompletableFuture.completedFuture(null);
    }
}

@Configuration
@EnableAsync
public class AsyncConfig {
    
    @Bean
    public TaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("Email-");
        executor.initialize();
        return executor;
    }
}
```

### 30. How do you monitor Spring Boot applications?
**Spring Boot Actuator**: Built-in monitoring endpoints
**Micrometer**: Metrics collection
**Prometheus**: Metrics monitoring
**Grafana**: Visualization
**ELK Stack**: Logging and monitoring
**New Relic**: APM monitoring
**Datadog**: Infrastructure monitoring

## Real-World Scenarios

### 31. How would you implement a complete e-commerce REST API?
```java
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    
    @GetMapping
    public Page<Product> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = Sort.by(Sort.Direction.fromString(sortDir), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return productService.getProducts(category, search, pageable);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Product createProduct(@Valid @RequestBody ProductDto productDto) {
        return productService.createProduct(productDto);
    }
    
    @GetMapping("/{id}/reviews")
    public List<Review> getProductReviews(@PathVariable Long id) {
        return productService.getProductReviews(id);
    }
    
    @PostMapping("/{id}/reviews")
    @PreAuthorize("isAuthenticated()")
    public Review addReview(@PathVariable Long id, @Valid @RequestBody ReviewDto reviewDto) {
        return productService.addReview(id, reviewDto);
    }
}
```

### 32. How would you implement a real-time notification system?
```java
@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    @PostMapping("/send")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> sendNotification(@RequestBody NotificationDto notification) {
        // Save notification
        Notification savedNotification = notificationService.save(notification);
        
        // Send to specific user
        if (notification.getUserId() != null) {
            messagingTemplate.convertAndSendToUser(
                notification.getUserId().toString(),
                "/queue/notifications",
                savedNotification
            );
        } else {
            // Send to all users
            messagingTemplate.convertAndSend("/topic/notifications", savedNotification);
        }
        
        return ResponseEntity.ok().build();
    }
}

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic", "/queue");
        config.setApplicationDestinationPrefixes("/app");
    }
    
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws").withSockJS();
    }
}
```

### 33. How would you implement a file management system?
```java
@RestController
@RequestMapping("/api/v1/files")
public class FileController {
    
    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(required = false) String description) {
        
        // Validate file
        if (file.isEmpty()) {
            throw new BadRequestException("Please select a file to upload");
        }
        
        // Check file size
        if (file.getSize() > 10 * 1024 * 1024) {
            throw new BadRequestException("File size exceeds 10MB limit");
        }
        
        // Check file type
        String contentType = file.getContentType();
        if (!Arrays.asList("image/jpeg", "image/png", "application/pdf").contains(contentType)) {
            throw new BadRequestException("Only JPEG, PNG, and PDF files are allowed");
        }
        
        // Store file
        String fileName = fileStorageService.storeFile(file);
        
        // Create file record
        FileMetadata fileMetadata = new FileMetadata();
        fileMetadata.setFileName(fileName);
        fileMetadata.setOriginalFileName(file.getOriginalFilename());
        fileMetadata.setContentType(contentType);
        fileMetadata.setSize(file.getSize());
        fileMetadata.setDescription(description);
        
        FileMetadata savedFile = fileMetadataService.save(fileMetadata);
        
        return ResponseEntity.ok(new FileUploadResponse(savedFile));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) {
        FileMetadata fileMetadata = fileMetadataService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("File", "id", id));
        
        Resource resource = fileStorageService.loadFileAsResource(fileMetadata.getFileName());
        
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(fileMetadata.getContentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "attachment; filename=\"" + fileMetadata.getOriginalFileName() + "\"")
                .body(resource);
    }
}
```

### 34. How would you implement a rate limiting system?
```java
@Component
public class RateLimitingFilter implements Filter {
    
    @Autowired
    private RateLimiter rateLimiter;
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                         FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String clientId = getClientId(httpRequest);
        
        if (rateLimiter.tryAcquire(clientId)) {
            chain.doFilter(request, response);
        } else {
            httpResponse.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            httpResponse.getWriter().write("Rate limit exceeded");
        }
    }
    
    private String getClientId(HttpServletRequest request) {
        String clientId = request.getHeader("X-Client-ID");
        if (clientId == null) {
            clientId = request.getRemoteAddr();
        }
        return clientId;
    }
}

@Service
public class RateLimiter {
    
    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();
    private final long capacity;
    private final long refillTokens;
    private final long refillPeriod;
    
    public RateLimiter(@Value("${rate.limit.capacity:100}") long capacity,
                       @Value("${rate.limit.refill-tokens:10}") long refillTokens,
                       @Value("${rate.limit.refill-period:1}") long refillPeriod) {
        this.capacity = capacity;
        this.refillTokens = refillTokens;
        this.refillPeriod = refillPeriod;
    }
    
    public boolean tryAcquire(String clientId) {
        Bucket bucket = buckets.computeIfAbsent(clientId, k -> 
            new Bucket(capacity, refillTokens, refillPeriod));
        
        return bucket.tryConsume(1);
    }
}
```

### 35. How would you implement a comprehensive logging system?
```java
@Component
public class RequestLoggingFilter implements Filter {
    
    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                         FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        long startTime = System.currentTimeMillis();
        String requestId = UUID.randomUUID().toString();
        
        // Log request
        logger.info("Request {} - {} {} - {}", 
                   requestId, 
                   httpRequest.getMethod(), 
                   httpRequest.getRequestURI(), 
                   getClientInfo(httpRequest));
        
        try {
            chain.doFilter(request, response);
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            
            // Log response
            logger.info("Response {} - {} - {}ms", 
                       requestId, 
                       httpResponse.getStatus(), 
                       duration);
        }
    }
    
    private String getClientInfo(HttpServletRequest request) {
        return String.format("IP=%s, User-Agent=%s, Referer=%s",
                           request.getRemoteAddr(),
                           request.getHeader("User-Agent"),
                           request.getHeader("Referer"));
    }
}

@Configuration
public class LoggingConfig {
    
    @Bean
    public Logger logger() {
        return LoggerFactory.getLogger(RestApiApplication.class);
    }
}
```

## Summary

Spring Boot REST API development requires understanding:
- **Spring Boot Fundamentals**: Auto-configuration, starters, embedded servers
- **REST Principles**: HTTP methods, status codes, statelessness
- **Spring MVC**: Controllers, request mapping, response handling
- **Data Persistence**: Spring Data JPA, repositories, entities
- **Security**: Spring Security, authentication, authorization
- **Validation**: Bean validation, custom validators
- **Exception Handling**: Global exception handling, error responses
- **Testing**: Unit tests, integration tests, mocking
- **Performance**: Caching, connection pooling, async processing
- **Documentation**: Swagger/OpenAPI, API documentation
- **Monitoring**: Actuator, metrics, health checks

Mastering these concepts enables building robust, scalable, and maintainable REST APIs with Spring Boot.
