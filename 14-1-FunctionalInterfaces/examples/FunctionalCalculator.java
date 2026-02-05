/**
 * FunctionalCalculator - Calculator implemented using functional interfaces
 * 
 * This program demonstrates:
 * - Building a calculator with functional interfaces
 * - Operation composition and chaining
 * - Lazy evaluation of calculations
 * - Error handling with functional approaches
 * - Extensible operation system
 * - History and undo functionality
 * - Performance optimization with memoization
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class FunctionalCalculator {
    
    public static void main(String[] args) {
        System.out.println("=== Functional Calculator ===\n");
        
        // Demonstrate basic operations
        demonstrateBasicOperations();
        
        // Demonstrate operation composition
        demonstrateOperationComposition();
        
        // Demonstrate lazy evaluation
        demonstrateLazyEvaluation();
        
        // Demonstrate error handling
        demonstrateErrorHandling();
        
        // Demonstrate history and undo
        demonstrateHistoryAndUndo();
        
        // Demonstrate performance optimization
        demonstratePerformanceOptimization();
        
        // Demonstrate extensible operations
        demonstrateExtensibleOperations();
        
        System.out.println("Functional calculator demonstration completed!");
    }
    
    // Demonstrate basic operations
    private static void demonstrateBasicOperations() {
        System.out.println("--- Basic Operations ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Basic arithmetic operations
        System.out.println("5 + 3 = " + calculator.calculate(5, 3, Operation.ADD));
        System.out.println("5 - 3 = " + calculator.calculate(5, 3, Operation.SUBTRACT));
        System.out.println("5 * 3 = " + calculator.calculate(5, 3, Operation.MULTIPLY));
        System.out.println("5 / 3 = " + calculator.calculate(5, 3, Operation.DIVIDE));
        
        // Custom operations
        System.out.println("5 ^ 3 = " + calculator.calculate(5, 3, Operation.POWER));
        System.out.println("max(5, 3) = " + calculator.calculate(5, 3, Operation.MAX));
        System.out.println("min(5, 3) = " + calculator.calculate(5, 3, Operation.MIN));
        
        // Chained operations
        double result = calculator.chain(5)
            .apply(Operation.ADD, 3)
            .apply(Operation.MULTIPLY, 2)
            .apply(Operation.SUBTRACT, 4)
            .getResult();
        
        System.out.println("Chain: ((5 + 3) * 2) - 4 = " + result);
        
        System.out.println();
    }
    
    // Demonstrate operation composition
    private static void demonstrateOperationComposition() {
        System.out.println("--- Operation Composition ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Create composite operations
        BiFunction<Double, Double, Double> addAndMultiply = 
            Operation.ADD.getFunction().andThen(result -> result * 2);
        
        BiFunction<Double, Double, Double> multiplyAndSubtract = 
            Operation.MULTIPLY.getFunction().andThen(result -> result - 5);
        
        System.out.println("(5 + 3) * 2 = " + addAndMultiply.apply(5.0, 3.0));
        System.out.println("(5 * 3) - 5 = " + multiplyAndSubtract.apply(5.0, 3.0));
        
        // Complex composition
        Function<Double, Double> complexOperation = 
            ((Function<Double, Double>) x -> x + 10)
            .andThen(x -> x * 2)
            .andThen(x -> x - 5)
            .andThen(Math::sqrt);
        
        System.out.println("sqrt((5 + 10) * 2 - 5) = " + complexOperation.apply(5.0));
        
        // Operation pipelines
        List<Operation> operations = Arrays.asList(
            Operation.ADD, Operation.MULTIPLY, Operation.SUBTRACT
        );
        
        double pipelineResult = calculator.pipeline(5, operations, Arrays.asList(3, 2, 4));
        System.out.println("Pipeline: 5 + 3 * 2 - 4 = " + pipelineResult);
        
        System.out.println();
    }
    
    // Demonstrate lazy evaluation
    private static void demonstrateLazyEvaluation() {
        System.out.println("--- Lazy Evaluation ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Lazy calculation
        LazyCalculation lazyCalc = new LazyCalculation(() -> {
            System.out.println("Performing expensive calculation...");
            try {
                Thread.sleep(1000); // Simulate expensive operation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return calculator.calculate(100, 50, Operation.MULTIPLY);
        });
        
        System.out.println("Lazy calculation created");
        System.out.println("Getting result: " + lazyCalc.get());
        System.out.println("Getting result again: " + lazyCalc.get()); // Cached
        
        // Conditional lazy evaluation
        Supplier<Double> conditionalCalc = () -> {
            System.out.println("Conditional calculation executed");
            return calculator.calculate(25, 4, Operation.POWER);
        };
        
        boolean useExpensive = Math.random() > 0.5;
        if (useExpensive) {
            System.out.println("Conditional result: " + conditionalCalc.get());
        } else {
            System.out.println("Conditional calculation skipped");
        }
        
        // Lazy operation chain
        LazyChain<Double> lazyChain = LazyChain.start(10)
            .then(Operation.ADD, 5)
            .then(Operation.MULTIPLY, 2)
            .then(Operation.SUBTRACT, 3);
        
        System.out.println("Lazy chain created");
        System.out.println("Chain result: " + lazyChain.evaluate());
        
        System.out.println();
    }
    
    // Demonstrate error handling
    private static void demonstrateErrorHandling() {
        System.out.println("--- Error Handling ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Safe division
        TryResult<Double> safeDivide = calculator.safeCalculate(10, 0, Operation.DIVIDE);
        if (safeDivide.isSuccess()) {
            System.out.println("10 / 0 = " + safeDivide.getValue());
        } else {
            System.out.println("10 / 0 failed: " + safeDivide.getError());
        }
        
        // Validation before calculation
        ValidationResult validationResult = calculator.validateAndCalculate(-5, 3, Operation.MULTIPLY);
        if (validationResult.isValid()) {
            System.out.println("-5 * 3 = " + validationResult.getValue());
        } else {
            System.out.println("Validation failed: " + validationResult.getErrors());
        }
        
        // Error recovery
        TryResult<Double> recoveredResult = calculator.calculateWithFallback(
            10, 0, Operation.DIVIDE, 1.0);
        System.out.println("10 / 0 with fallback = " + recoveredResult.getValue());
        
        // Batch error handling
        List<CalculationRequest> requests = Arrays.asList(
            new CalculationRequest(10, 2, Operation.DIVIDE),
            new CalculationRequest(5, 0, Operation.DIVIDE),  // Will fail
            new CalculationRequest(8, 4, Operation.MULTIPLY),
            new CalculationRequest(15, -3, Operation.ADD)   // Will fail validation
        );
        
        List<TryResult<Double>> results = calculator.batchCalculate(requests);
        
        System.out.println("Batch calculation results:");
        for (int i = 0; i < requests.size(); i++) {
            CalculationRequest req = requests.get(i);
            TryResult<Double> result = results.get(i);
            if (result.isSuccess()) {
                System.out.printf("  %s %s %s = %.2f%n", 
                    req.getA(), req.getOperation(), req.getB(), result.getValue());
            } else {
                System.out.printf("  %s %s %s failed: %s%n", 
                    req.getA(), req.getOperation(), req.getB(), result.getError());
            }
        }
        
        System.out.println();
    }
    
    // Demonstrate history and undo
    private static void demonstrateHistoryAndUndo() {
        System.out.println("--- History and Undo ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Perform calculations with history
        calculator.calculateWithHistory(5, 3, Operation.ADD);      // 8
        calculator.calculateWithHistory(8, 2, Operation.MULTIPLY);    // 16
        calculator.calculateWithHistory(16, 4, Operation.SUBTRACT);    // 12
        calculator.calculateWithHistory(12, 3, Operation.DIVIDE);      // 4
        
        System.out.println("Current result: " + calculator.getCurrentResult());
        System.out.println("Calculation history:");
        calculator.getHistory().forEach(calc -> 
            System.out.println("  " + calc));
        
        // Undo operations
        System.out.println("Undoing last calculation...");
        calculator.undo();
        System.out.println("Current result after undo: " + calculator.getCurrentResult());
        
        System.out.println("Undoing another calculation...");
        calculator.undo();
        System.out.println("Current result after second undo: " + calculator.getCurrentResult());
        
        // Redo operations
        System.out.println("Redoing calculation...");
        calculator.redo();
        System.out.println("Current result after redo: " + calculator.getCurrentResult());
        
        System.out.println();
    }
    
    // Demonstrate performance optimization
    private static void demonstratePerformanceOptimization() {
        System.out.println("--- Performance Optimization ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Memoized expensive operations
        BiFunction<Double, Double, Double> expensivePower = memoize((base, exp) -> {
            System.out.println("Computing " + base + " ^ " + exp);
            return Math.pow(base, exp);
        });
        
        System.out.println("First call: " + expensivePower.apply(2.0, 10.0));
        System.out.println("Second call (cached): " + expensivePower.apply(2.0, 10.0));
        
        // Parallel batch processing
        List<CalculationRequest> largeBatch = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            largeBatch.add(new CalculationRequest(
                Math.random() * 100, 
                Math.random() * 10, 
                Operation.MULTIPLY
            ));
        }
        
        long startTime = System.currentTimeMillis();
        List<TryResult<Double>> parallelResults = calculator.parallelBatchCalculate(largeBatch);
        long parallelTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        List<TryResult<Double>> sequentialResults = calculator.batchCalculate(largeBatch);
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Processed " + largeBatch.size() + " calculations:");
        System.out.println("Sequential time: " + sequentialTime + " ms");
        System.out.println("Parallel time: " + parallelTime + " ms");
        System.out.println("Speedup: " + (double) sequentialTime / parallelTime + "x");
        
        System.out.println();
    }
    
    // Demonstrate extensible operations
    private static void demonstrateExtensibleOperations() {
        System.out.println("--- Extensible Operations ---");
        
        FunctionalCalculator calculator = new FunctionalCalculator();
        
        // Register custom operations
        calculator.registerOperation("MODULO", (a, b) -> a % b);
        calculator.registerOperation("AVERAGE", (a, b) -> (a + b) / 2);
        calculator.registerOperation("GEOMETRIC_MEAN", (a, b) -> Math.sqrt(a * b));
        
        // Use custom operations
        System.out.println("10 % 3 = " + calculator.calculateCustom(10, 3, "MODULO"));
        System.out.println("average(10, 20) = " + calculator.calculateCustom(10, 20, "AVERAGE"));
        System.out.println("geometric_mean(10, 20) = " + calculator.calculateCustom(10, 20, "GEOMETRIC_MEAN"));
        
        // Create operation chain with custom operations
        double customChain = calculator.chain(100)
            .applyCustom("AVERAGE", 50)
            .applyCustom("MODULO", 7)
            .apply(Operation.MULTIPLY, 2)
            .getResult();
        
        System.out.println("Custom chain: ((100 + 50) / 2) % 7 * 2 = " + customChain);
        
        System.out.println();
    }
    
    // Helper methods
    private static <T, R> BiFunction<T, R> memoize(BiFunction<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return key -> cache.computeIfAbsent(key, function);
    }
}

// Main calculator class
class FunctionalCalculator {
    private double currentResult;
    private final List<Calculation> history;
    private final Stack<Calculation> undoStack;
    private final Stack<Calculation> redoStack;
    private final Map<String, BiFunction<Double, Double, Double>> customOperations;
    
    public FunctionalCalculator() {
        this.currentResult = 0;
        this.history = new ArrayList<>();
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        this.customOperations = new HashMap<>();
    }
    
    // Basic calculation
    public double calculate(double a, double b, Operation operation) {
        double result = operation.getFunction().apply(a, b);
        addToHistory(a, b, operation, result);
        return result;
    }
    
    // Safe calculation with error handling
    public TryResult<Double> safeCalculate(double a, double b, Operation operation) {
        try {
            double result = operation.getFunction().apply(a, b);
            addToHistory(a, b, operation, result);
            return TryResult.success(result);
        } catch (Exception e) {
            return TryResult.failure(e.getMessage());
        }
    }
    
    // Validation and calculation
    public ValidationResult validateAndCalculate(double a, double b, Operation operation) {
        List<String> errors = new ArrayList<>();
        
        // Validate inputs
        if (operation == Operation.DIVIDE && b == 0) {
            errors.add("Division by zero is not allowed");
        }
        
        if (operation == Operation.POWER && a < 0 && b % 1 != 0) {
            errors.add("Negative base with non-integer exponent not allowed");
        }
        
        if (!errors.isEmpty()) {
            return ValidationResult.invalid(errors);
        }
        
        double result = operation.getFunction().apply(a, b);
        addToHistory(a, b, operation, result);
        return ValidationResult.valid(result);
    }
    
    // Calculation with fallback
    public TryResult<Double> calculateWithFallback(double a, double b, Operation operation, double fallback) {
        TryResult<Double> result = safeCalculate(a, b, operation);
        return result.isSuccess() ? result : TryResult.success(fallback);
    }
    
    // Batch calculation
    public List<TryResult<Double>> batchCalculate(List<CalculationRequest> requests) {
        return requests.stream()
            .map(req -> safeCalculate(req.getA(), req.getB(), req.getOperation()))
            .collect(Collectors.toList());
    }
    
    // Parallel batch calculation
    public List<TryResult<Double>> parallelBatchCalculate(List<CalculationRequest> requests) {
        return requests.parallelStream()
            .map(req -> safeCalculate(req.getA(), req.getB(), req.getOperation()))
            .collect(Collectors.toList());
    }
    
    // Operation chaining
    public CalculationChain chain(double startValue) {
        return new CalculationChain(startValue, this);
    }
    
    // Operation pipeline
    public double pipeline(double start, List<Operation> operations, List<Double> operands) {
        double result = start;
        for (int i = 0; i < operations.size() && i < operands.size(); i++) {
            result = operations.get(i).getFunction().apply(result, operands.get(i));
            addToHistory(result, operands.get(i), operations.get(i), result);
        }
        return result;
    }
    
    // History management
    public void calculateWithHistory(double a, double b, Operation operation) {
        calculate(a, b, operation);
    }
    
    public double getCurrentResult() {
        return currentResult;
    }
    
    public List<Calculation> getHistory() {
        return new ArrayList<>(history);
    }
    
    public void undo() {
        if (!undoStack.isEmpty()) {
            Calculation lastCalc = undoStack.pop();
            redoStack.push(lastCalc);
            
            // Recalculate current result
            if (!history.isEmpty()) {
                currentResult = 0;
            } else {
                Calculation prevCalc = history.get(history.size() - 2);
                currentResult = prevCalc != null ? prevCalc.getResult() : 0;
            }
        }
    }
    
    public void redo() {
        if (!redoStack.isEmpty()) {
            Calculation nextCalc = redoStack.pop();
            undoStack.push(nextCalc);
            currentResult = nextCalc.getResult();
        }
    }
    
    // Custom operations
    public void registerOperation(String name, BiFunction<Double, Double, Double> operation) {
        customOperations.put(name, operation);
    }
    
    public double calculateCustom(double a, double b, String operationName) {
        BiFunction<Double, Double, Double> operation = customOperations.get(operationName);
        if (operation == null) {
            throw new IllegalArgumentException("Unknown operation: " + operationName);
        }
        
        double result = operation.apply(a, b);
        addToHistory(a, b, null, result); // Custom operation
        return result;
    }
    
    // Helper methods
    private void addToHistory(double a, double b, Operation operation, double result) {
        Calculation calc = new Calculation(a, b, operation, result);
        history.add(calc);
        undoStack.push(calc);
        redoStack.clear(); // Clear redo stack on new calculation
        currentResult = result;
    }
}

// Supporting enums and classes
enum Operation {
    ADD(Double::sum),
    SUBTRACT((a, b) -> a - b),
    MULTIPLY((a, b) -> a * b),
    DIVIDE((a, b) -> {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }),
    POWER(Math::pow),
    MAX(Math::max),
    MIN(Math::min);
    
    private final BiFunction<Double, Double, Double> function;
    
    Operation(BiFunction<Double, Double, Double> function) {
        this.function = function;
    }
    
    public BiFunction<Double, Double, Double> getFunction() {
        return function;
    }
}

class Calculation {
    private final double a;
    private final double b;
    private final Operation operation;
    private final double result;
    private final long timestamp;
    
    public Calculation(double a, double b, Operation operation, double result) {
        this.a = a;
        this.b = b;
        this.operation = operation;
        this.result = result;
        this.timestamp = System.currentTimeMillis();
    }
    
    public double getA() { return a; }
    public double getB() { return b; }
    public Operation getOperation() { return operation; }
    public double getResult() { return result; }
    public long getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return String.format("%.2f %s %.2f = %.2f", a, operation, b, result);
    }
}

class CalculationRequest {
    private final double a;
    private final double b;
    private final Operation operation;
    
    public CalculationRequest(double a, double b, Operation operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }
    
    public double getA() { return a; }
    public double getB() { return b; }
    public Operation getOperation() { return operation; }
}

// Result classes
class TryResult<T> {
    private final T value;
    private final String error;
    private final boolean success;
    
    private TryResult(T value, String error, boolean success) {
        this.value = value;
        this.error = error;
        this.success = success;
    }
    
    public static <T> TryResult<T> success(T value) {
        return new TryResult<>(value, null, true);
    }
    
    public static <T> TryResult<T> failure(String error) {
        return new TryResult<>(null, error, false);
    }
    
    public boolean isSuccess() { return success; }
    public T getValue() { return value; }
    public String getError() { return error; }
}

class ValidationResult {
    private final Double value;
    private final List<String> errors;
    private final boolean valid;
    
    private ValidationResult(Double value, List<String> errors, boolean valid) {
        this.value = value;
        this.errors = errors;
        this.valid = valid;
    }
    
    public static ValidationResult valid(double value) {
        return new ValidationResult(value, Collections.emptyList(), true);
    }
    
    public static ValidationResult invalid(List<String> errors) {
        return new ValidationResult(null, errors, false);
    }
    
    public boolean isValid() { return valid; }
    public Double getValue() { return value; }
    public List<String> getErrors() { return errors; }
}

// Lazy evaluation classes
class LazyCalculation {
    private final Supplier<Double> calculation;
    private volatile Double cachedResult;
    private volatile boolean computed;
    
    public LazyCalculation(Supplier<Double> calculation) {
        this.calculation = calculation;
    }
    
    public Double get() {
        if (!computed) {
            synchronized (this) {
                if (!computed) {
                    cachedResult = calculation.get();
                    computed = true;
                }
            }
        }
        return cachedResult;
    }
}

class LazyChain<T> {
    private T currentValue;
    private final List<OperationStep> steps;
    
    private LazyChain(T startValue) {
        this.currentValue = startValue;
        this.steps = new ArrayList<>();
    }
    
    public static <T> LazyChain<T> start(T value) {
        return new LazyChain<>(value);
    }
    
    public LazyChain<T> then(Operation operation, double operand) {
        steps.add(new OperationStep(operation, operand));
        return this;
    }
    
    public LazyChain<T> thenCustom(String operationName, double operand) {
        steps.add(new OperationStep(operationName, operand));
        return this;
    }
    
    @SuppressWarnings("unchecked")
    public T evaluate() {
        T result = currentValue;
        for (OperationStep step : steps) {
            if (step.getOperation() != null) {
                result = (T) Double.valueOf(
                    step.getOperation().getFunction().apply(((Double) result), step.getOperand())
                );
            }
            // Handle custom operations here if needed
        }
        return result;
    }
    
    private static class OperationStep {
        private final Operation operation;
        private final String customOperation;
        private final double operand;
        
        public OperationStep(Operation operation, double operand) {
            this.operation = operation;
            this.customOperation = null;
            this.operand = operand;
        }
        
        public OperationStep(String customOperation, double operand) {
            this.operation = null;
            this.customOperation = customOperation;
            this.operand = operand;
        }
        
        public Operation getOperation() { return operation; }
        public String getCustomOperation() { return customOperation; }
        public double getOperand() { return operand; }
    }
}

// Calculation chain for fluent interface
class CalculationChain {
    private double currentValue;
    private final FunctionalCalculator calculator;
    
    public CalculationChain(double startValue, FunctionalCalculator calculator) {
        this.currentValue = startValue;
        this.calculator = calculator;
    }
    
    public CalculationChain apply(Operation operation, double operand) {
        currentValue = operation.getFunction().apply(currentValue, operand);
        return this;
    }
    
    public CalculationChain applyCustom(String operationName, double operand) {
        currentValue = calculator.calculateCustom(currentValue, operand, operationName);
        return this;
    }
    
    public double getResult() {
        return currentValue;
    }
}
