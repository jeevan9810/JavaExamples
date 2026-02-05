/**
 * StreamProcessing - Comprehensive stream processing with lambda expressions
 * 
 * This program demonstrates:
 * - Stream creation and manipulation
 * - Filtering and mapping operations
 * - Reduction operations
 * - Collecting and grouping
 * - Parallel stream processing
 * - Custom collectors
 * - Real-world data processing examples
 * - Stream performance optimization
 * - Error handling in streams
 * - Complex data processing pipelines
 */

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class StreamProcessing {
    
    public static void main(String[] args) {
        System.out.println("=== Stream Processing with Lambdas ===\n");
        
        // Demonstrate stream creation and manipulation
        demonstrateStreamCreation();
        
        // Demonstrate filtering and mapping
        demonstrateFilteringAndMapping();
        
        // Demonstrate reduction operations
        demonstrateReductionOperations();
        
        // Demonstrate collecting and grouping
        demonstrateCollectingAndGrouping();
        
        // Demonstrate parallel processing
        demonstrateParallelProcessing();
        
        // Demonstrate custom collectors
        demonstrateCustomCollectors();
        
        // Demonstrate real-world data processing
        demonstrateRealWorldProcessing();
        
        // Demonstrate performance optimization
        demonstrateStreamOptimization();
        
        // Demonstrate error handling
        demonstrateErrorHandling();
        
        // Demonstrate complex data pipelines
        demonstrateComplexPipelines();
        
        System.out.println("Stream processing demonstration completed!");
    }
    
    // Demonstrate stream creation and manipulation
    private static void demonstrateStreamCreation() {
        System.out.println("--- Stream Creation and Manipulation ---");
        
        // From collections
        List<String> list = Arrays.asList("apple", "banana", "cherry", "date");
        Stream<String> listStream = list.stream();
        
        // From arrays
        String[] array = {"x", "y", "z"};
        Stream<String> arrayStream = Arrays.stream(array);
        
        // From values
        Stream<Integer> intStream = IntStream.of(1, 2, 3, 4, 5);
        
        // Generate infinite stream
        Stream<Integer> infiniteStream = Stream.generate(() -> (int) (Math.random() * 100));
        Stream<Integer> limitedStream = infiniteStream.limit(10);
        
        // Iterate stream
        Stream<Integer> iteratedStream = Stream.iterate(0, n -> n + 1).limit(5);
        
        // Concatenate streams
        Stream<String> concatenated = Stream.concat(listStream, arrayStream);
        
        System.out.println("From list: " + listStream.count() + " elements");
        System.out.println("From array: " + arrayStream.count() + " elements");
        System.out.println("From values: " + intStream.count() + " elements");
        System.out.println("Infinite stream: " + infiniteStream.count() + " elements");
        System.out.println("Limited stream: " + limitedStream.count() + " elements");
        System.out.println("Iterated stream: " + iteratedStream.count() + " elements");
        System.out.println("Concatenated stream: " + concatenated.count() + " elements");
        
        System.out.println();
    }
    
    // Demonstrate filtering and mapping
    private static void demonstrateFilteringAndMapping() {
        System.out.println("--- Filtering and Mapping ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry", "fig", "grape", "orange");
        
        // Basic filtering
        List<String> startsWithA = words.stream()
            .filter(s -> s.startsWith("a"))
            .collect(Collectors.toList());
        
        System.out.println("Words starting with 'a': " + startsWithA);
        
        // Chaining filters
        List<String> startsWithAAndLong = words.stream()
            .filter(s -> s.startsWith("a"))
            .filter(s -> s.length() > 5)
            .collect(Collectors.toList());
        
        System.out.println("Words starting with 'a' and longer than 5: " + startsWithAAndLong);
        
        // Mapping with method references
        List<Integer> lengths = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        
        System.out.println("Word lengths: " + lengths);
        
        // Flat mapping
        List<String> characters = words.stream()
            .flatMap(word -> Arrays.stream(word.split("")))
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("Unique characters: " + characters);
        
        // Filtering and mapping combined
        List<String> processed = words.stream()
            .filter(s -> s.length() > 3 && s.contains("e"))
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("Words with 'e' and length > 3: " + processed);
        
        // Map to different types
        Map<String, Integer> wordLengths = words.stream()
            .collect(Collectors.toMap(
                Function.identity(),
                String::length
            ));
        
        System.out.println("Word lengths: " + wordLengths);
        
        System.out.println();
    }
    
    // Demonstrate reduction operations
    private static void demonstrateReductionOperations() {
        System.out.println("--- Reduction Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Sum reduction
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);
        
        // Product reduction
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b));
        System.out.println("Product: " + product);
        
        // Min reduction
        Optional<Integer> min = numbers.stream()
            .min(Integer::compareTo);
        System.out.println("Min: " + min.orElse(-1));
        
        // Max reduction
        Optional<Integer> max = numbers.stream()
            .max(Integer::compareTo);
        System.out.println("Max: " + max.orElse(-1));
        
        // Custom reduction
        String concatenated = numbers.stream()
            .map(Object::toString)
            .reduce("", (s1, s2) -> s1 + s2);
        
        System.out.println("Concatenated: " + concatenated);
        
        // Parallel reduction
        int parallelSum = numbers.parallelStream()
            .reduce(0, Integer::sum);
        System.out.println("Parallel sum: " + parallelSum);
        
        // Average reduction
        OptionalDouble average = numbers.stream()
            .mapToInt(Integer::intValue)
            .average();
        System.out.println("Average: " + average.orElse(0.0));
        
        // Counting
        long count = numbers.stream().count();
        System.out.println("Count: " + count);
        
        System.out.println();
    }
    
    // Demonstrate collecting and grouping
    private static void demonstrateCollectingAndGrouping() {
        System.out.println("--- Collecting and Grouping ---");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Sales"),
            new Person("Charlie", 35, "Engineering"),
            new Person("Diana", 28, "Marketing"),
            new Person("Eve", 22, "HR"),
            new Person("Frank", 32, "IT")
        );
        
        // Basic collecting
        List<String> names = people.stream()
            .map(Person::getName)
            .collect(Collectors.toList());
        
        System.out.println("All names: " + names);
        
        // Grouping by department
        Map<String, List<Person>> byDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        
        System.out.println("Grouped by department:");
        byDepartment.forEach((dept, deptPeople) -> {
            System.out.println("  " + dept + ":");
            deptPeople.forEach(person -> 
                System.out.println("    " + person.getName()));
        });
        
        // Grouping by age ranges
        Map<String, List<Person>> byAgeGroup = people.stream()
            .collect(Collectors.groupingBy(person -> {
                if (person.getAge() < 25) return "Young";
                if (person.getAge() < 35) return "Middle";
                return "Senior";
                return "Old";
            }));
        
        System.out.println("\nGrouped by age group:");
        byAgeGroup.forEach((group, group) -> {
            System.out.println("  " + group + ":");
            group.forEach(person -> 
                System.out.println("    " + person.getName() + 
                                 " (" + person.getAge() + ")");
        });
        
        // Partitioning
        Map<Boolean, List<Person>> byDepartment = people.stream()
            .collect(Collectors.partitioningBy(
                person -> person.getDepartment().equals("Engineering")
            ));
        
        System.out.println("\nPartitioned by Engineering status:");
        System.out.println("  True (Engineering): " + byDepartment.get(true));
        System.out.println("  False (others): " + byDepartment.get(false));
        
        // Collecting to maps
        Map<String, Integer> nameLengths = people.stream()
            .collect(Collectors.toMap(
                Person::getName,
                String::length
            ));
        
        System.out.println("\nName lengths: " + nameLengths);
        
        // Collecting to specific collections
        Map<String, Set<String>> uniqueDepartments = people.stream()
            .map(Person::getDepartment)
            .collect(Collectors.toSet());
        
        System.out.println("Unique departments: " + uniqueDepartments);
        
        // Collecting to summaries
        Map<String, IntSummaryStatistics> statsByDept = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment,
                Collectors.summarizingInt(Person::getAge)));
        
        System.out.println("\nAge statistics by department:");
        statsByDept.forEach((dept, stats) -> {
            System.out.println("  " + dept + ":");
            System.out.println("    Count: " + stats.getCount());
            System.out.println("    Average: " + stats.getAverage());
            System.out.println("    Min: " + stats.getMin());
            System.out.println("    Max: " + stats.getMax());
        });
        
        System.out.println();
    }
    
    // Demonstrate parallel processing
    private static void demonstrateParallelProcessing() {
        System.out.println("--- Parallel Processing ---");
        
        List<Integer> largeList = new ArrayList<>();
        for (int i = 1; i <= 1000000; i++) {
            largeList.add(i);
        }
        
        // Sequential processing
        long startTime = System.currentTimeMillis();
        long sequentialCount = largeList.stream()
            .filter(n -> n % 2 == 0)
            .count();
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        // Parallel processing
        startTime = System.currentTimeMillis();
        long parallelCount = largeList.parallelStream()
            .filter(n -> n % 2 == 0)
            .count();
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Large dataset size: " + largeList.size());
        System.out.println("Sequential processing time: " + sequentialTime + " ms");
        System.out.println("Parallel processing time: " + parallelTime + " ms");
        System.out.println("Speedup: " + 
                         (double) sequentialTime / (double) parallelTime) + "x");
        
        // Parallel processing with custom thread pool
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        startTime = System.currentTimeMillis();
        List<Future<Long>> futures = largeList.stream()
            .map(n -> CompletableFuture.supplyAsync(() -> {
                long count = largeList.stream()
                    .filter(n -> n % 2 == 0)
                    .count();
                return (long) count;
            }))
            .collect(Collectors.toList());
        
        long threadPoolTime = System.currentTimeMillis() - startTime;
        
        // Wait for all futures to complete
        long totalThreadPoolCount = futures.stream()
            .mapToLong(f -> {
                try {
                    return f.get();
                } catch (Exception e) {
                    return 0;
                }
            })
            .mapToLong(Long::parseLong)
            .reduce(0L, Long::sum);
        
        System.out.println("Thread pool processing time: " + threadPoolTime + " ms");
        System.out.println("Thread pool count: " + threadPoolCount.get());
        System.out.println("Total even numbers: " + 
                         threadPoolCount.get().stream().reduce(0L, Long::sum));
        
        System.out.println();
    }
    
    // Demonstrate custom collectors
    private static void demonstrateCustomCollectors() {
        System.out.println("--- Custom Collectors ---");
        
        // Custom collector for joining strings
        Collector<String, ?, String> customJoining = Collector.of(
            StringBuilder::new,
            (sb, str) -> {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(str);
            },
            StringBuilder::append,
            StringBuilder::toString
        );
        
        List<String> words = Arrays.asList("Hello", "World", "Java", "Streams");
        String joined = words.stream().collect(customJoining);
        System.out.println("Custom joined: " + joined);
        
        // Custom collector for statistics
        Collector<String, ?, IntSummaryStatistics> statsCollector = Collector.of(
            IntSummaryStatistics::new,
            (stats, str) -> {
                stats.accept(str.length());
            },
            (stats1, stats2) -> {
                stats.combine(stats1, stats2);
            },
            stats -> stats
        );
        
        IntSummaryStatistics stats = words.stream()
            .collect(statsCollector);
        
        System.out.println("Statistics:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Min: " + stats.getMin());
        System.out.println("Max: " + stats.getMax());
        
        // Custom collector for grouping by first character
        Collector<String, Map<Character, List<String>> firstCharGrouping = Collector.of(
            HashMap::new,
            (map, str) -> {
                char firstChar = str.isEmpty() ? ' ' ' : str.charAt(0);
                map.computeIfAbsent(firstChar, k -> new ArrayList<>())
                    .add(str));
            },
            (map1, map2) -> {
                map1.forEach((k, v) -> {
                    map2.computeIfAbsent(k, k -> new ArrayList<>()).add(v));
                });
                return map2;
            }
        );
        
        Map<Character, List<String>> charGroups = words.stream()
            .collect(firstCharGrouping);
        
        System.out.println("Words grouped by first character:");
        charGroups.forEach((ch, list) -> 
            System.out.println(ch + ": " + list));
        });
        
        System.out.println();
    }
    
    // Demonstrate real-world data processing
    private static void demonstrateRealWorldProcessing() {
        System.out.println("--- Real-World Data Processing ---");
        
        // Log file analysis
        Path logFile = Paths.get("application.log");
        
        try {
            // Parse log entries and analyze with streams
            Map<String, Long> errorCounts = Files.lines(logFile)
                .filter(line -> line.contains("ERROR"))
                .map(line -> line.split("\\s+")[0])
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .flatMap(Map::values)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .flatMap(Map::values)
                .collect(Collectors.summingLong()));
            
            // Find most common errors
            String mostCommonError = errorCounts.entrySet().stream()
                .max(Map.Entry::comparingByValue().reversed())
                .map(Map.Entry::getKey);
            
            System.out.println("Most common error: " + mostCommonError);
            
            // Find error patterns
            errorCounts.entrySet().stream()
                .forEach((error, count) -> {
                    System.out.println("Error " + error + ": " + count + " " + 
                                 (double) count / totalErrors * 100) + "%");
                });
            
            System.out.println("\nError patterns:");
            errorCounts.forEach((error, count) -> {
                if (error.contains("DATABASE")) {
                    System.out.println("Database errors: " + count);
                }
                if (error.contains("TIMEOUT")) {
                    System.out.println("Timeout errors: " + count);
                }
            });
            
            System.out.println();
        }
            
        } catch (IOException e) {
            System.err.println("Error reading log file: " + e.getMessage());
        }
        
        // CSV data processing
        Path csvFile = Paths.get("data.csv");
        try {
            List<PersonRecord> records = Files.lines(csvFile)
                .skip(1) // Skip header
                .map(line -> parseCsvLine(line))
                .filter(record -> record.getAge() >= 18)
                .collect(Collectors.toList());
            
            System.out.println("Adult records (age >= 18): " + records.size());
            
            // Calculate statistics
            DoubleSummaryStatistics stats = records.stream()
                .collect(Collectors.summarizingDouble(PersonRecord::getSalary));
            
            System.out.println("Salary statistics:");
            System.out.println("Count: " + stats.getCount());
            System.out.println("Average: " + stats.getAverage());
            System.out.println("Min: " + stats.getMin());
            System.out.println("Max: " + stats.getMax());
            
            // Group by department
            Map<String, List<PersonRecord>> byDept = records.stream()
                .collect(Collectors.groupingBy(PersonRecord::getDepartment));
            
            System.out.println("\nRecords by department:");
            byDept.forEach((dept, deptRecords) -> {
                DoubleSummaryStatistics deptStats = deptRecords.stream()
                    .collect(Collectors.summarizingDouble(PersonRecord::getSalary));
                
                System.out.println("  " + dept + ":");
                System.out.println("    Count: " + deptStats.getCount());
                System.out.println("    Average salary: " + deptStats.getAverage());
                System.out.println("Min salary: " + deptStats.getMin());
                System.out.println("Max salary: " + deptStats.getMax());
            });
            
            System.out.println();
        }
        
        } catch (IOException e) {
            System.err.println("Error processing CSV: " + e.getMessage());
        }
        
        // Text file processing
        Path textFile = Paths.get("document.txt");
        try {
            // Word frequency analysis
            Map<String, Long> wordFrequencies = Files.lines(textFile)
                .flatMap(line -> Arrays.stream(line.split("\\s+"))
                .filter(word -> !word.isEmpty())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            
            // Find most common words
            String mostCommonWord = wordFrequencies.entrySet().stream()
                .max(Map.Entry.comparingByValue().reversed())
                .map(Map.Entry::getKey());
            
            System.out.println("Most common word: " + mostCommonWord);
            
            // Word length distribution
            Map<Integer, Long> lengthDistribution = wordFrequencies.entrySet().stream()
                .collect(Collectors.groupingBy(
                    length -> length,
                    Collectors.summingLong()
                ));
            
            System.out.println("\nWord length distribution:");
            lengthDistribution.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach((length, count) -> 
                    System.out.println("Length " + length + " characters: " + count));
                });
            
            System.out.println();
        }
        
        } catch (IOException e) {
            System.err.println("Error processing text file: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Helper method to parse CSV line
    private static PersonRecord parseCsvLine(String line) {
        String[] fields = line.split(",");
        if (fields.length >= 3) {
            try {
                return new PersonRecord(
                    fields[0].trim(),
                    fields[1].trim(),
                    Integer.parseInt(fields[2].trim()),
                    fields.length > 3 ? Double.parseDouble(fields[3].trim()) : 0.0
                );
            } catch (Exception e) {
                return new PersonRecord("Unknown", 0, "Unknown", 0.0);
            }
    }
    
    // Person record for CSV processing
    static class PersonRecord {
        private String name;
        private int age;
        private String department;
        private double salary;
        
        public PersonRecord(String name, int age, String department, double salary) {
            this.name = name;
            this.age = age;
            this.department = department;
            this.salary = salary;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        
        @Override
        public String toString() {
            return String.format("%s, %d, %s, %.2f", 
                           name, department, salary);
        }
    }
    
    // Helper class for CSV parsing
    static class CsvParser {
        public static PersonRecord parseLine(String line) {
            String[] fields = line.split(",");
            if (fields.length >= 4) {
                try {
                    return new PersonRecord(
                        fields[0].trim(),
                        Integer.parseInt(fields[1].trim()),
                        fields[2].trim(),
                        Double.parseDouble(fields[3].trim())
                    );
                } catch (Exception e) {
                    return new PersonRecord("Parse Error: " + line);
                }
            }
        }
    }
    
    // Helper class for statistics
    static class IntSummaryStatistics {
        private int count;
        private long sum;
        private double min;
        private double average;
        private double max;
        
        public IntSummaryStatistics() {
            this.count = 0;
            this.sum = 0;
            this.min = Double.MAX_VALUE;
            this.average = 0.0;
            this.max = Double.MIN_VALUE;
        }
        
        public void accept(int count, int sum, double min, double max, double average) {
            this.count = count;
            this.sum = sum;
            this.min = min;
            this.max = max;
            this.average = average;
        }
        
        public int getCount() { return count; }
        public long getSum() { return sum; }
        public double getMin() { return min; }
        public double getMax() { return max; }
        public double getAverage() { return average; }
    }
}
