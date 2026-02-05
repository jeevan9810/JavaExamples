/**
 * AnnotationProcessor - Practical annotation processing example
 * 
 * This program demonstrates:
 * - Runtime annotation processing
 * - Custom annotation processors
 * - Annotation-based configuration
 * - Annotation-based code generation
 * - Annotation scanning utilities
 */

import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

public class AnnotationProcessor {
    
    public static void main(String[] args) {
        System.out.println("=== Annotation Processor ===\n");
        
        // Create annotation processor
        CustomAnnotationProcessor processor = new CustomAnnotationProcessor();
        
        // Process different types of annotations
        processor.processClassAnnotations(AnnotatedService.class);
        processor.processMethodAnnotations(AnnotatedService.class);
        processor.processFieldAnnotations(AnnotatedService.class);
        
        // Create configuration from annotations
        Configuration config = processor.createConfiguration(AnnotatedService.class);
        System.out.println("Configuration: " + config);
        
        // Generate code from annotations
        CodeGenerator generator = new CodeGenerator();
        String generatedCode = generator.generateCode(AnnotatedService.class);
        System.out.println("Generated code:");
        System.out.println(generatedCode);
        
        // Scan for annotated classes
        AnnotationScanner scanner = new AnnotationScanner();
        Set<Class<?>> services = scanner.scanForServices();
        System.out.println("Found services: " + services.size());
        
        System.out.println("Annotation processor demonstration completed!");
    }
}

// Custom annotation processor
class CustomAnnotationProcessor {
    
    public void processClassAnnotations(Class<?> clazz) {
        System.out.println("Processing class annotations for: " + clazz.getSimpleName());
        
        ServiceConfig config = clazz.getAnnotation(ServiceConfig.class);
        if (config != null) {
            System.out.println("  Service name: " + config.name());
            System.out.println("  Version: " + config.version());
            System.out.println("  Enabled: " + config.enabled());
        }
        
        Component component = clazz.getAnnotation(Component.class);
        if (component != null) {
            System.out.println("  Component name: " + component.name());
            System.out.println("  Scope: " + component.scope());
        }
    }
    
    public void processMethodAnnotations(Class<?> clazz) {
        System.out.println("Processing method annotations for: " + clazz.getSimpleName());
        
        for (Method method : clazz.getDeclaredMethods()) {
            Transactional transactional = method.getAnnotation(Transactional.class);
            if (transactional != null) {
                System.out.println("  Method " + method.getName() + " is transactional:");
                System.out.println("    Read-only: " + transactional.readOnly());
                System.out.println("    Timeout: " + transactional.timeout());
            }
            
            Cacheable cacheable = method.getAnnotation(Cacheable.class);
            if (cacheable != null) {
                System.out.println("  Method " + method.getName() + " is cacheable:");
                System.out.println("    Key: " + cacheable.key());
                System.out.println("    TTL: " + cacheable.ttl());
            }
        }
    }
    
    public void processFieldAnnotations(Class<?> clazz) {
        System.out.println("Processing field annotations for: " + clazz.getSimpleName());
        
        for (Field field : clazz.getDeclaredFields()) {
            Autowired autowired = field.getAnnotation(Autowired.class);
            if (autowired != null) {
                System.out.println("  Field " + field.getName() + " is autowired:");
                System.out.println("    Required: " + autowired.required());
            }
            
            Value value = field.getAnnotation(Value.class);
            if (value != null) {
                System.out.println("  Field " + field.getName() + " has value:");
                System.out.println("    Expression: " + value.value());
                System.out.println("    Default: " + value.defaultValue());
            }
        }
    }
    
    public Configuration createConfiguration(Class<?> clazz) {
        Configuration config = new Configuration();
        
        ServiceConfig serviceConfig = clazz.getAnnotation(ServiceConfig.class);
        if (serviceConfig != null) {
            config.setServiceName(serviceConfig.name());
            config.setVersion(serviceConfig.version());
            config.setEnabled(serviceConfig.enabled());
        }
        
        Component component = clazz.getAnnotation(Component.class);
        if (component != null) {
            config.setComponentName(component.name());
            config.setScope(component.scope());
        }
        
        return config;
    }
}

// Configuration class
class Configuration {
    private String serviceName;
    private String version;
    private boolean enabled;
    private String componentName;
    private String scope;
    
    // Getters and setters
    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    
    public String getComponentName() { return componentName; }
    public void setComponentName(String componentName) { this.componentName = componentName; }
    
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    
    @Override
    public String toString() {
        return String.format("Configuration{serviceName='%s', version='%s', enabled=%s, componentName='%s', scope='%s'}", 
                           serviceName, version, enabled, componentName, scope);
    }
}

// Code generator
class CodeGenerator {
    
    public String generateCode(Class<?> clazz) {
        StringBuilder code = new StringBuilder();
        
        code.append("// Generated code for ").append(clazz.getSimpleName()).append("\n");
        code.append("public class ").append(clazz.getSimpleName()).append("Generated {\n");
        
        // Generate getters for annotated fields
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(GenerateGetter.class)) {
                generateGetter(code, field);
            }
            
            if (field.isAnnotationPresent(GenerateSetter.class)) {
                generateSetter(code, field);
            }
        }
        
        code.append("}\n");
        return code.toString();
    }
    
    private void generateGetter(StringBuilder code, Field field) {
        String fieldName = field.getName();
        String methodName = "get" + capitalize(fieldName);
        String returnType = field.getType().getSimpleName();
        
        code.append("    public ").append(returnType).append(" ").append(methodName)
            .append("() {\n");
        code.append("        return this.").append(fieldName).append(";\n");
        code.append("    }\n");
    }
    
    private void generateSetter(StringBuilder code, Field field) {
        String fieldName = field.getName();
        String methodName = "set" + capitalize(fieldName);
        String paramType = field.getType().getSimpleName();
        
        code.append("    public void ").append(methodName).append("(")
            .append(paramType).append(" ").append(fieldName).append(") {\n");
        code.append("        this.").append(fieldName).append(" = ").append(fieldName).append(";\n");
        code.append("    }\n");
    }
    
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}

// Annotation scanner
class AnnotationScanner {
    
    public Set<Class<?>> scanForServices() {
        Set<Class<?>> services = new HashSet<>();
        
        // In real implementation, scan classpath
        // For demo, add known classes
        services.add(AnnotatedService.class);
        services.add(AnotherService.class);
        
        return services;
    }
}

// Custom annotations for processing

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ServiceConfig {
    String name() default "";
    String version() default "1.0";
    boolean enabled() default true;
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Component {
    String name() default "";
    String scope() default "singleton";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Transactional {
    boolean readOnly() default false;
    int timeout() default 30;
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Cacheable {
    String key() default "";
    int ttl() default 3600;
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Autowired {
    boolean required() default true;
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Value {
    String value() default "";
    String defaultValue() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface GenerateGetter {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface GenerateSetter {}

// Test classes with annotations

@ServiceConfig(name = "UserService", version = "2.0", enabled = true)
@Component(name = "userComponent", scope = "prototype")
class AnnotatedService {
    
    @Autowired(required = true)
    private DatabaseService databaseService;
    
    @Value(value = "${app.timeout}", defaultValue = "5000")
    private String timeout;
    
    @Transactional(readOnly = false, timeout = 60)
    @Cacheable(key = "userCache", ttl = 1800)
    public User findUser(String id) {
        System.out.println("Finding user with ID: " + id);
        return new User(id, "John Doe");
    }
    
    @Transactional(readOnly = true, timeout = 30)
    public List<User> findAllUsers() {
        System.out.println("Finding all users");
        return Arrays.asList(new User("1", "John Doe"), new User("2", "Jane Smith"));
    }
}

@ServiceConfig(name = "AnotherService", version = "1.5", enabled = true)
class AnotherService {
    
    @GenerateGetter
    @GenerateSetter
    private String serviceField;
    
    public void performService() {
        System.out.println("Another service performing");
    }
}

// Supporting classes
class DatabaseService {
    @Override
    public String toString() {
        return "DatabaseService instance";
    }
}

class User {
    private String id;
    private String name;
    
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    @Override
    public String toString() {
        return String.format("User{id='%s', name='%s'}", id, name);
    }
}
