package com.javaexamples.inner.examples;

import java.util.*;
import java.util.function.*;

/**
 * InnerClassExamples - Comprehensive inner class examples
 * 
 * This class demonstrates:
 * - Real-world inner class applications
 * - Event handling with inner classes
 * - Iterator pattern with inner classes
 * - Builder pattern with inner classes
 * - Strategy pattern with inner classes
 * - Observer pattern with inner classes
 * - Inner classes in collections
 * - Inner classes for data structures
 */

public class InnerClassExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Inner Class Examples ===");
        
        demonstrateEventHandling();
        demonstrateIteratorPattern();
        demonstrateBuilderPattern();
        demonstrateStrategyPattern();
        demonstrateObserverPattern();
        demonstrateCollectionInnerClasses();
        demonstrateDataStructures();
        demonstrateFunctionalInterfaces();
        
        System.out.println("=== Inner Class Examples Completed ===");
    }
    
    /**
     * Demonstrates event handling with inner classes
     */
    public static void demonstrateEventHandling() {
        System.out.println("\n--- Event Handling with Inner Classes ---");
        
        // Button class with event handling
        Button button = new Button("Click Me");
        
        // Anonymous inner class for event handling
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Button clicked! Source: " + e.getSource());
            }
        });
        
        // Lambda expression (modern approach)
        button.addActionListener(e -> System.out.println("Lambda click: " + e.getSource()));
        
        // Simulate button click
        button.click();
        button.click();
        
        // Multiple event types
        TextField textField = new TextField();
        textField.addTextListener(new TextListener() {
            @Override
            public void textChanged(TextEvent e) {
                System.out.println("Text changed: " + e.getText());
            }
        });
        
        textField.setText("Hello");
        textField.setText("Hello World");
    }
    
    /**
     * Demonstrates iterator pattern with inner classes
     */
    public static void demonstrateIteratorPattern() {
        System.out.println("\n--- Iterator Pattern with Inner Classes ---");
        
        // Custom collection with inner iterator
        StringList stringList = new StringList();
        stringList.add("First");
        stringList.add("Second");
        stringList.add("Third");
        
        // Using custom iterator
        Iterator<String> iterator = stringList.iterator();
        System.out.println("Iterating with custom iterator:");
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }
        
        // Using enhanced for loop (requires Iterable)
        System.out.println("Iterating with enhanced for loop:");
        for (String item : stringList) {
            System.out.println("  " + item);
        }
        
        // Generic collection with inner iterator
        GenericList<Integer> intList = new GenericList<>();
        intList.add(10);
        intList.add(20);
        intList.add(30);
        
        System.out.println("Generic list iteration:");
        for (Integer num : intList) {
            System.out.println("  " + num);
        }
    }
    
    /**
     * Demonstrates builder pattern with inner classes
     */
    public static void demonstrateBuilderPattern() {
        System.out.println("\n--- Builder Pattern with Inner Classes ---");
        
        // Using builder pattern
        Person person = new Person.Builder()
            .name("John Doe")
            .age(30)
            .email("john@example.com")
            .address("123 Main St")
            .phone("555-1234")
            .build();
        
        System.out.println("Built person: " + person);
        
        // Nested builder for complex objects
        Computer computer = new Computer.Builder()
            .cpu("Intel i7")
            .memory("16GB")
            .storage("512GB SSD")
            .gpu("NVIDIA RTX 3080")
            .build();
        
        System.out.println("Built computer: " + computer);
        
        // Builder with validation
        try {
            Person invalidPerson = new Person.Builder()
                .name("") // Invalid: empty name
                .age(-5) // Invalid: negative age
                .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrates strategy pattern with inner classes
     */
    public static void demonstrateStrategyPattern() {
        System.out.println("\n--- Strategy Pattern with Inner Classes ---");
        
        // Context with different strategies
        SortContext context = new SortContext();
        
        int[] numbers = {5, 2, 8, 1, 9, 3};
        
        // Bubble sort strategy
        context.setSortStrategy(new BubbleSortStrategy());
        context.sort(numbers.clone());
        
        // Quick sort strategy
        context.setSortStrategy(new QuickSortStrategy());
        context.sort(numbers.clone());
        
        // Merge sort strategy
        context.setSortStrategy(new MergeSortStrategy());
        context.sort(numbers.clone());
        
        // Payment processing with different strategies
        PaymentProcessor processor = new PaymentProcessor();
        
        // Credit card payment
        processor.setPaymentStrategy(new CreditCardStrategy());
        processor.processPayment(100.0);
        
        // PayPal payment
        processor.setPaymentStrategy(new PayPalStrategy());
        processor.processPayment(50.0);
        
        // Bank transfer payment
        processor.setPaymentStrategy(new BankTransferStrategy());
        processor.processPayment(75.0);
    }
    
    /**
     * Demonstrates observer pattern with inner classes
     */
    public static void demonstrateObserverPattern() {
        System.out.println("\n--- Observer Pattern with Inner Classes ---");
        
        // Weather station subject
        WeatherStation weatherStation = new WeatherStation();
        
        // Display observers
        weatherStation.addObserver(new CurrentConditionsDisplay());
        weatherStation.addObserver(new StatisticsDisplay());
        weatherStation.addObserver(new ForecastDisplay());
        
        // Anonymous observer
        weatherStation.addObserver(new WeatherObserver() {
            @Override
            public void update(WeatherData data) {
                System.out.println("Anonymous observer: " + data);
            }
        });
        
        // Simulate weather changes
        weatherStation.setMeasurements(25.0, 65.0, 30.4);
        weatherStation.setMeasurements(27.0, 70.0, 29.2);
        weatherStation.setMeasurements(23.0, 90.0, 29.2);
    }
    
    /**
     * Demonstrates inner classes in collections
     */
    public static void demonstrateCollectionInnerClasses() {
        System.out.println("\n--- Inner Classes in Collections ---");
        
        // Custom map with inner entry class
        SimpleMap<String, Integer> map = new SimpleMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        System.out.println("Simple map contents:");
        for (SimpleMap.Entry<String, Integer> entry : map.entries()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
        
        // Custom set with inner iterator
        SimpleSet<String> set = new SimpleSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");
        
        System.out.println("Simple set contents:");
        for (String item : set) {
            System.out.println("  " + item);
        }
        
        // Custom queue with inner node class
        SimpleQueue<String> queue = new SimpleQueue<>();
        queue.enqueue("First");
        queue.enqueue("Second");
        queue.enqueue("Third");
        
        System.out.println("Queue operations:");
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
    }
    
    /**
     * Demonstrates inner classes for data structures
     */
    public static void demonstrateDataStructures() {
        System.out.println("\n--- Inner Classes for Data Structures ---");
        
        // Binary tree with inner node class
        BinaryTree<Integer> tree = new BinaryTree<>();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        
        System.out.println("Binary tree inorder traversal:");
        tree.inorderTraversal();
        
        // Linked list with inner node class
        LinkedList<String> list = new LinkedList<>();
        list.add("Node 1");
        list.add("Node 2");
        list.add("Node 3");
        
        System.out.println("Linked list contents:");
        list.display();
        
        // Stack with inner node class
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Stack operations:");
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
    }
    
    /**
     * Demonstrates functional interfaces with inner classes
     */
    public static void demonstrateFunctionalInterfaces() {
        System.out.println("\n--- Functional Interfaces with Inner Classes ---");
        
        // Custom functional interface with inner class implementation
        StringProcessor processor = new StringProcessor() {
            @Override
            public String process(String input) {
                return input.toUpperCase().trim();
            }
        };
        
        String result = processor.process("  hello world  ");
        System.out.println("Processed string: '" + result + "'");
        
        // Predicate implementation
        Predicate<String> lengthPredicate = new Predicate<String>() {
            @Override
            public boolean test(String s) {
                return s != null && s.length() > 5;
            }
        };
        
        List<String> words = Arrays.asList("apple", "cat", "banana", "dog", "elephant");
        List<String> longWords = filter(words, lengthPredicate);
        System.out.println("Long words: " + longWords);
        
        // Function implementation
        Function<String, Integer> stringLength = new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s != null ? s.length() : 0;
            }
        };
        
        List<Integer> lengths = map(words, stringLength);
        System.out.println("Word lengths: " + lengths);
        
        // Consumer implementation
        Consumer<String> printer = new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println("Printing: " + s);
            }
        };
        
        System.out.println("Consumer output:");
        words.forEach(printer);
    }
    
    // Supporting classes for examples
    
    // Event handling classes
    static class Button {
        private String label;
        private List<ActionListener> listeners = new ArrayList<>();
        
        public Button(String label) {
            this.label = label;
        }
        
        public void addActionListener(ActionListener listener) {
            listeners.add(listener);
        }
        
        public void click() {
            ActionEvent event = new ActionEvent(this);
            for (ActionListener listener : listeners) {
                listener.actionPerformed(event);
            }
        }
        
        @Override
        public String toString() {
            return "Button[" + label + "]";
        }
    }
    
    static class ActionEvent {
        private Object source;
        
        public ActionEvent(Object source) {
            this.source = source;
        }
        
        public Object getSource() {
            return source;
        }
    }
    
    interface ActionListener {
        void actionPerformed(ActionEvent e);
    }
    
    static class TextField {
        private String text = "";
        private List<TextListener> listeners = new ArrayList<>();
        
        public void addTextListener(TextListener listener) {
            listeners.add(listener);
        }
        
        public void setText(String text) {
            this.text = text;
            notifyListeners();
        }
        
        private void notifyListeners() {
            TextEvent event = new TextEvent(text);
            for (TextListener listener : listeners) {
                listener.textChanged(event);
            }
        }
    }
    
    static class TextEvent {
        private String text;
        
        public TextEvent(String text) {
            this.text = text;
        }
        
        public String getText() {
            return text;
        }
    }
    
    interface TextListener {
        void textChanged(TextEvent e);
    }
    
    // Iterator pattern classes
    static class StringList implements Iterable<String> {
        private String[] items = new String[10];
        private int size = 0;
        
        public void add(String item) {
            if (size < items.length) {
                items[size++] = item;
            }
        }
        
        @Override
        public Iterator<String> iterator() {
            return new StringIterator();
        }
        
        private class StringIterator implements Iterator<String> {
            private int current = 0;
            
            @Override
            public boolean hasNext() {
                return current < size;
            }
            
            @Override
            public String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return items[current++];
            }
        }
    }
    
    static class GenericList<T> implements Iterable<T> {
        private Object[] items = new Object[10];
        private int size = 0;
        
        public void add(T item) {
            if (size < items.length) {
                items[size++] = item;
            }
        }
        
        @Override
        public Iterator<T> iterator() {
            return new GenericIterator();
        }
        
        private class GenericIterator implements Iterator<T> {
            private int current = 0;
            
            @Override
            public boolean hasNext() {
                return current < size;
            }
            
            @Override
            @SuppressWarnings("unchecked")
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return (T) items[current++];
            }
        }
    }
    
    // Builder pattern classes
    static class Person {
        private final String name;
        private final int age;
        private final String email;
        private final String address;
        private final String phone;
        
        private Person(Builder builder) {
            this.name = builder.name;
            this.age = builder.age;
            this.email = builder.email;
            this.address = builder.address;
            this.phone = builder.phone;
        }
        
        public static class Builder {
            private String name = "";
            private int age = 0;
            private String email = "";
            private String address = "";
            private String phone = "";
            
            public Builder name(String name) {
                this.name = name;
                return this;
            }
            
            public Builder age(int age) {
                this.age = age;
                return this;
            }
            
            public Builder email(String email) {
                this.email = email;
                return this;
            }
            
            public Builder address(String address) {
                this.address = address;
                return this;
            }
            
            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }
            
            public Person build() {
                validate();
                return new Person(this);
            }
            
            private void validate() {
                if (name == null || name.trim().isEmpty()) {
                    throw new IllegalArgumentException("Name cannot be empty");
                }
                if (age < 0 || age > 150) {
                    throw new IllegalArgumentException("Age must be between 0 and 150");
                }
            }
        }
        
        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, email='%s', address='%s', phone='%s'}",
                name, age, email, address, phone);
        }
    }
    
    static class Computer {
        private final String cpu;
        private final String memory;
        private final String storage;
        private final String gpu;
        
        private Computer(Builder builder) {
            this.cpu = builder.cpu;
            this.memory = builder.memory;
            this.storage = builder.storage;
            this.gpu = builder.gpu;
        }
        
        public static class Builder {
            private String cpu = "";
            private String memory = "";
            private String storage = "";
            private String gpu = "";
            
            public Builder cpu(String cpu) {
                this.cpu = cpu;
                return this;
            }
            
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }
            
            public Builder storage(String storage) {
                this.storage = storage;
                return this;
            }
            
            public Builder gpu(String gpu) {
                this.gpu = gpu;
                return this;
            }
            
            public Computer build() {
                return new Computer(this);
            }
        }
        
        @Override
        public String toString() {
            return String.format("Computer{cpu='%s', memory='%s', storage='%s', gpu='%s'}",
                cpu, memory, storage, gpu);
        }
    }
    
    // Strategy pattern classes
    interface SortStrategy {
        void sort(int[] array);
    }
    
    static class SortContext {
        private SortStrategy strategy;
        
        public void setSortStrategy(SortStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void sort(int[] array) {
            System.out.println("Using " + strategy.getClass().getSimpleName() + ":");
            strategy.sort(array.clone());
        }
    }
    
    static class BubbleSortStrategy implements SortStrategy {
        @Override
        public void sort(int[] array) {
            for (int i = 0; i < array.length - 1; i++) {
                for (int j = 0; j < array.length - i - 1; j++) {
                    if (array[j] > array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                }
            }
            System.out.println("  Sorted: " + Arrays.toString(array));
        }
    }
    
    static class QuickSortStrategy implements SortStrategy {
        @Override
        public void sort(int[] array) {
            quickSort(array, 0, array.length - 1);
            System.out.println("  Sorted: " + Arrays.toString(array));
        }
        
        private void quickSort(int[] array, int low, int high) {
            if (low < high) {
                int pi = partition(array, low, high);
                quickSort(array, low, pi - 1);
                quickSort(array, pi + 1, high);
            }
        }
        
        private int partition(int[] array, int low, int high) {
            int pivot = array[high];
            int i = (low - 1);
            
            for (int j = low; j < high; j++) {
                if (array[j] < pivot) {
                    i++;
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
            
            int temp = array[i + 1];
            array[i + 1] = array[high];
            array[high] = temp;
            
            return i + 1;
        }
    }
    
    static class MergeSortStrategy implements SortStrategy {
        @Override
        public void sort(int[] array) {
            mergeSort(array, 0, array.length - 1);
            System.out.println("  Sorted: " + Arrays.toString(array));
        }
        
        private void mergeSort(int[] array, int left, int right) {
            if (left < right) {
                int mid = left + (right - left) / 2;
                mergeSort(array, left, mid);
                mergeSort(array, mid + 1, right);
                merge(array, left, mid, right);
            }
        }
        
        private void merge(int[] array, int left, int mid, int right) {
            int n1 = mid - left + 1;
            int n2 = right - mid;
            
            int[] L = new int[n1];
            int[] R = new int[n2];
            
            for (int i = 0; i < n1; i++) {
                L[i] = array[left + i];
            }
            for (int j = 0; j < n2; j++) {
                R[j] = array[mid + 1 + j];
            }
            
            int i = 0, j = 0, k = left;
            while (i < n1 && j < n2) {
                if (L[i] <= R[j]) {
                    array[k] = L[i];
                    i++;
                } else {
                    array[k] = R[j];
                    j++;
                }
                k++;
            }
            
            while (i < n1) {
                array[k] = L[i];
                i++;
                k++;
            }
            
            while (j < n2) {
                array[k] = R[j];
                j++;
                k++;
            }
        }
    }
    
    // Payment processing classes
    interface PaymentStrategy {
        void processPayment(double amount);
    }
    
    static class PaymentProcessor {
        private PaymentStrategy strategy;
        
        public void setPaymentStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void processPayment(double amount) {
            strategy.processPayment(amount);
        }
    }
    
    static class CreditCardStrategy implements PaymentStrategy {
        @Override
        public void processPayment(double amount) {
            System.out.println("  Processing credit card payment: $" + amount);
        }
    }
    
    static class PayPalStrategy implements PaymentStrategy {
        @Override
        public void processPayment(double amount) {
            System.out.println("  Processing PayPal payment: $" + amount);
        }
    }
    
    static class BankTransferStrategy implements PaymentStrategy {
        @Override
        public void processPayment(double amount) {
            System.out.println("  Processing bank transfer: $" + amount);
        }
    }
    
    // Observer pattern classes
    static class WeatherStation {
        private List<WeatherObserver> observers = new ArrayList<>();
        private WeatherData data;
        
        public void addObserver(WeatherObserver observer) {
            observers.add(observer);
        }
        
        public void setMeasurements(double temperature, double humidity, double pressure) {
            this.data = new WeatherData(temperature, humidity, pressure);
            notifyObservers();
        }
        
        private void notifyObservers() {
            for (WeatherObserver observer : observers) {
                observer.update(data);
            }
        }
    }
    
    static class WeatherData {
        private final double temperature;
        private final double humidity;
        private final double pressure;
        
        public WeatherData(double temperature, double humidity, double pressure) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.pressure = pressure;
        }
        
        @Override
        public String toString() {
            return String.format("WeatherData{temp=%.1f, humidity=%.1f, pressure=%.1f}",
                temperature, humidity, pressure);
        }
    }
    
    interface WeatherObserver {
        void update(WeatherData data);
    }
    
    static class CurrentConditionsDisplay implements WeatherObserver {
        @Override
        public void update(WeatherData data) {
            System.out.println("  Current conditions: " + data);
        }
    }
    
    static class StatisticsDisplay implements WeatherObserver {
        private List<WeatherData> history = new ArrayList<>();
        
        @Override
        public void update(WeatherData data) {
            history.add(data);
            if (history.size() >= 2) {
                double avgTemp = history.stream()
                    .mapToDouble(d -> d.temperature)
                    .average()
                    .orElse(0);
                System.out.println("  Statistics: Avg temp = " + avgTemp);
            }
        }
    }
    
    static class ForecastDisplay implements WeatherObserver {
        private double lastPressure;
        
        @Override
        public void update(WeatherData data) {
            if (lastPressure != 0) {
                if (data.pressure > lastPressure) {
                    System.out.println("  Forecast: Improving weather");
                } else if (data.pressure < lastPressure) {
                    System.out.println("  Forecast: Cooler, rainy weather");
                } else {
                    System.out.println("  Forecast: More of the same");
                }
            }
            lastPressure = data.pressure;
        }
    }
    
    // Collection classes with inner classes
    static class SimpleMap<K, V> {
        private Entry[] entries = new Entry[10];
        private int size = 0;
        
        public void put(K key, V value) {
            if (size < entries.length) {
                entries[size++] = new Entry(key, value);
            }
        }
        
        public Iterable<Entry<K, V>> entries() {
            return Arrays.asList(Arrays.copyOf(entries, size));
        }
        
        static class Entry<K, V> {
            private final K key;
            private final V value;
            
            public Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
            
            public K getKey() { return key; }
            public V getValue() { return value; }
        }
    }
    
    static class SimpleSet<T> implements Iterable<T> {
        private Object[] items = new Object[10];
        private int size = 0;
        
        public void add(T item) {
            if (!contains(item) && size < items.length) {
                items[size++] = item;
            }
        }
        
        private boolean contains(T item) {
            for (int i = 0; i < size; i++) {
                if (items[i].equals(item)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public Iterator<T> iterator() {
            return new SetIterator();
        }
        
        private class SetIterator implements Iterator<T> {
            private int current = 0;
            
            @Override
            public boolean hasNext() {
                return current < size;
            }
            
            @Override
            @SuppressWarnings("unchecked")
            public T next() {
                return (T) items[current++];
            }
        }
    }
    
    static class SimpleQueue<T> {
        private static class Node<T> {
            T data;
            Node<T> next;
            
            Node(T data) {
                this.data = data;
            }
        }
        
        private Node<T> front;
        private Node<T> rear;
        
        public void enqueue(T item) {
            Node<T> newNode = new Node<>(item);
            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }
        
        public T dequeue() {
            if (front == null) {
                throw new NoSuchElementException("Queue is empty");
            }
            T data = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return data;
        }
    }
    
    // Data structure classes
    static class BinaryTree<T extends Comparable<T>> {
        private static class Node<T> {
            T data;
            Node<T> left;
            Node<T> right;
            
            Node(T data) {
                this.data = data;
            }
        }
        
        private Node<T> root;
        
        public void insert(T data) {
            root = insert(root, data);
        }
        
        private Node<T> insert(Node<T> node, T data) {
            if (node == null) {
                return new Node<>(data);
            }
            
            if (data.compareTo(node.data) < 0) {
                node.left = insert(node.left, data);
            } else {
                node.right = insert(node.right, data);
            }
            
            return node;
        }
        
        public void inorderTraversal() {
            inorder(root);
        }
        
        private void inorder(Node<T> node) {
            if (node != null) {
                inorder(node.left);
                System.out.println("  " + node.data);
                inorder(node.right);
            }
        }
    }
    
    static class LinkedList<T> {
        private static class Node<T> {
            T data;
            Node<T> next;
            
            Node(T data) {
                this.data = data;
            }
        }
        
        private Node<T> head;
        
        public void add(T data) {
            Node<T> newNode = new Node<>(data);
            if (head == null) {
                head = newNode;
            } else {
                Node<T> current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
        }
        
        public void display() {
            Node<T> current = head;
            while (current != null) {
                System.out.println("  " + current.data);
                current = current.next;
            }
        }
    }
    
    static class Stack<T> {
        private static class Node<T> {
            T data;
            Node<T> next;
            
            Node(T data) {
                this.data = data;
            }
        }
        
        private Node<T> top;
        
        public void push(T data) {
            Node<T> newNode = new Node<>(data);
            newNode.next = top;
            top = newNode;
        }
        
        public T pop() {
            if (top == null) {
                throw new NoSuchElementException("Stack is empty");
            }
            T data = top.data;
            top = top.next;
            return data;
        }
    }
    
    // Functional interfaces
    interface StringProcessor {
        String process(String input);
    }
    
    // Utility methods
    private static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    private static <T, R> List<R> map(List<T> list, Function<T, R> function) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }
}
