/**
 * GenericDataStructures - Comprehensive generic data structures implementation
 * 
 * This program demonstrates:
 * - Generic tree implementation
 * - Generic stack implementation
 * - Generic queue implementation
 * - Generic graph implementation
 * - Generic cache implementation
 * - Generic utility classes
 * - Type-safe collections
 * - Performance considerations
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class GenericDataStructures {
    
    public static void main(String[] args) {
        System.out.println("=== Generic Data Structures ===\n");
        
        // Demonstrate generic tree
        demonstrateGenericTree();
        
        // Demonstrate generic stack
        demonstrateGenericStack();
        
        // Demonstrate generic queue
        demonstrateGenericQueue();
        
        // Demonstrate generic graph
        demonstrateGenericGraph();
        
        // Demonstrate generic cache
        demonstrateGenericCache();
        
        // Demonstrate type-safe collections
        demonstrateTypeSafeCollections();
        
        // Demonstrate performance comparison
        demonstratePerformanceComparison();
        
        System.out.println("Generic data structures demonstration completed!");
    }
    
    // Demonstrate generic tree
    private static void demonstrateGenericTree() {
        System.out.println("--- Generic Tree ---");
        
        GenericTree<String> stringTree = new GenericTree<>();
        stringTree.insert("Mango");
        stringTree.insert("Apple");
        stringTree.insert("Orange");
        stringTree.insert("Banana");
        stringTree.insert("Cherry");
        
        System.out.println("Tree structure:");
        stringTree.printTree();
        
        System.out.println("In-order traversal: " + stringTree.inOrderTraversal());
        System.out.println("Pre-order traversal: " + stringTree.preOrderTraversal());
        System.out.println("Post-order traversal: " + stringTree.postOrderTraversal());
        
        // Search operations
        System.out.println("Contains 'Apple': " + stringTree.contains("Apple"));
        System.out.println("Contains 'Grape': " + stringTree.contains("Grape"));
        
        // Tree statistics
        System.out.println("Tree height: " + stringTree.getHeight());
        System.out.println("Tree size: " + stringTree.getSize());
        
        System.out.println();
    }
    
    // Demonstrate generic stack
    private static void demonstrateGenericStack() {
        System.out.println("--- Generic Stack ---");
        
        GenericStack<Integer> intStack = new GenericStack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        
        System.out.println("Stack after pushes: " + intStack);
        
        System.out.println("Peek: " + intStack.peek());
        System.out.println("Pop: " + intStack.pop());
        System.out.println("Stack after pop: " + intStack);
        
        // Stack operations
        while (!intStack.isEmpty()) {
            System.out.println("Popped: " + intStack.pop());
        }
        
        System.out.println("Final stack: " + intStack);
        System.out.println("Stack size: " + intStack.size());
        
        System.out.println();
    }
    
    // Demonstrate generic queue
    private static void demonstrateGenericQueue() {
        System.out.println("--- Generic Queue ---");
        
        GenericQueue<String> stringQueue = new GenericQueue<>();
        stringQueue.enqueue("First");
        stringQueue.enqueue("Second");
        stringQueue.enqueue("Third");
        
        System.out.println("Queue after enqueues: " + stringQueue);
        
        System.out.println("Front: " + stringQueue.peek());
        System.out.println("Dequeue: " + stringQueue.dequeue());
        System.out.println("Queue after dequeue: " + stringQueue);
        
        // Queue operations
        while (!stringQueue.isEmpty()) {
            System.out.println("Dequeued: " + stringQueue.dequeue());
        }
        
        System.out.println("Final queue: " + stringQueue);
        System.out.println("Queue size: " + stringQueue.size());
        
        System.out.println();
    }
    
    // Demonstrate generic graph
    private static void demonstrateGenericGraph() {
        System.out.println("--- Generic Graph ---");
        
        GenericGraph<String> graph = new GenericGraph<>();
        
        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        
        // Add edges
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");
        graph.addEdge("D", "E");
        
        System.out.println("Graph vertices: " + graph.getVertices());
        System.out.println("Graph edges: " + graph.getEdges());
        
        // Graph algorithms
        List<String> bfsPath = graph.breadthFirstSearch("A", "E");
        List<String> dfsPath = graph.depthFirstSearch("A", "E");
        
        System.out.println("BFS path from A to E: " + bfsPath);
        System.out.println("DFS path from A to E: " + dfsPath);
        
        // Graph properties
        System.out.println("Is connected: " + graph.isConnected());
        System.out.println("Has cycle: " + graph.hasCycle());
        
        System.out.println();
    }
    
    // Demonstrate generic cache
    private static void demonstrateGenericCache() {
        System.out.println("--- Generic Cache ---");
        
        GenericCache<String, String> cache = new GenericCache<>(3);
        
        // Put operations
        cache.put("key1", "value1");
        cache.put("key2", "value2");
        cache.put("key3", "value3");
        
        System.out.println("Cache after puts: " + cache);
        System.out.println("Cache size: " + cache.size());
        
        // Get operations
        System.out.println("Get key1: " + cache.get("key1"));
        System.out.println("Get key2: " + cache.get("key2"));
        
        // Eviction
        cache.put("key4", "value4"); // Should evict oldest
        System.out.println("Cache after eviction: " + cache);
        
        // Cache statistics
        System.out.println("Hit rate: " + cache.getHitRate());
        System.out.println("Miss count: " + cache.getMissCount());
        
        System.out.println();
    }
    
    // Demonstrate type-safe collections
    private static void demonstrateTypeSafeCollections() {
        System.out.println("--- Type-Safe Collections ---");
        
        // Type-safe heterogeneous container
        TypeSafeContainer container = new TypeSafeContainer();
        container.put("String item");
        container.put(42);
        container.put(3.14);
        
        System.out.println("Container: " + container);
        
        // Type-safe operations
        String stringItem = container.get(String.class);
        Integer intItem = container.get(Integer.class);
        Double doubleItem = container.get(Double.class);
        
        System.out.println("String item: " + stringItem);
        System.out.println("Integer item: " + intItem);
        System.out.println("Double item: " + doubleItem);
        
        // Type-safe builder
        TypeSafeBuilder<String> builder = new TypeSafeBuilder<>();
        builder.add("Hello");
        builder.add("World");
        
        TypeSafeList<String> stringList = builder.build();
        System.out.println("Built list: " + stringList);
        
        System.out.println();
    }
    
    // Demonstrate performance comparison
    private static void demonstratePerformanceComparison() {
        System.out.println("--- Performance Comparison ---");
        
        final int OPERATIONS = 100000;
        
        // Compare ArrayList vs LinkedList for different operations
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        
        // Initialize both lists
        for (int i = 0; i < OPERATIONS; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        
        // Test random access performance
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            int randomIndex = (int) (Math.random() * OPERATIONS);
            arrayList.get(randomIndex);
        }
        long arrayListTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            int randomIndex = (int) (Math.random() * OPERATIONS);
            linkedList.get(randomIndex);
        }
        long linkedListTime = System.nanoTime() - startTime;
        
        System.out.println("Random access (1000 operations):");
        System.out.printf("ArrayList: %d ns%n", arrayListTime);
        System.out.printf("LinkedList: %d ns%n", linkedListTime);
        System.out.printf("ArrayList is %.1fx faster%n", 
                         (double) linkedListTime / arrayListTime);
        
        // Test insertion at beginning
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.add(0, i);
        }
        long arrayListInsertTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.add(0, i);
        }
        long linkedListInsertTime = System.nanoTime() - startTime;
        
        System.out.println("\nInsertion at beginning (1000 operations):");
        System.out.printf("ArrayList: %d ns%n", arrayListInsertTime);
        System.out.printf("LinkedList: %d ns%n", linkedListInsertTime);
        System.out.printf("LinkedList is %.1fx faster%n", 
                         (double) arrayListInsertTime / linkedListInsertTime);
        
        System.out.println();
    }
}

// Generic tree implementation
class GenericTree<T extends Comparable<T>> {
    private TreeNode<T> root;
    private int size;
    
    public GenericTree() {
        root = null;
        size = 0;
    }
    
    public void insert(T value) {
        root = insertRecursive(root, value);
        size++;
    }
    
    private TreeNode<T> insertRecursive(TreeNode<T> node, T value) {
        if (node == null) {
            return new TreeNode<>(value);
        }
        
        int cmp = value.compareTo(node.getValue());
        if (cmp < 0) {
            node.setLeft(insertRecursive(node.getLeft(), value));
        } else if (cmp > 0) {
            node.setRight(insertRecursive(node.getRight(), value));
        } else {
            // Handle duplicates
            node.setCount(node.getCount() + 1);
        }
        
        return node;
    }
    
    public boolean contains(T value) {
        return containsRecursive(root, value);
    }
    
    private boolean containsRecursive(TreeNode<T> node, T value) {
        if (node == null) {
            return false;
        }
        
        int cmp = value.compareTo(node.getValue());
        if (cmp < 0) {
            return containsRecursive(node.getLeft(), value);
        } else if (cmp > 0) {
            return containsRecursive(node.getRight(), value);
        } else {
            return true; // Found
        }
    }
    
    public List<T> inOrderTraversal() {
        List<T> result = new ArrayList<>();
        inOrderRecursive(root, result);
        return result;
    }
    
    private void inOrderRecursive(TreeNode<T> node, List<T> result) {
        if (node != null) {
            inOrderRecursive(node.getLeft(), result);
            for (int i = 0; i < node.getCount(); i++) {
                result.add(node.getValue());
            }
            inOrderRecursive(node.getRight(), result);
        }
    }
    
    public List<T> preOrderTraversal() {
        List<T> result = new ArrayList<>();
        preOrderRecursive(root, result);
        return result;
    }
    
    private void preOrderRecursive(TreeNode<T> node, List<T> result) {
        if (node != null) {
            for (int i = 0; i < node.getCount(); i++) {
                result.add(node.getValue());
            }
            preOrderRecursive(node.getLeft(), result);
            preOrderRecursive(node.getRight(), result);
        }
    }
    
    public List<T> postOrderTraversal() {
        List<T> result = new ArrayList<>();
        postOrderRecursive(root, result);
        return result;
    }
    
    private void postOrderRecursive(TreeNode<T> node, List<T> result) {
        if (node != null) {
            postOrderRecursive(node.getLeft(), result);
            postOrderRecursive(node.getRight(), result);
            for (int i = 0; i < node.getCount(); i++) {
                result.add(node.getValue());
            }
        }
    }
    
    public int getHeight() {
        return getHeightRecursive(root);
    }
    
    private int getHeightRecursive(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(getHeightRecursive(node.getLeft()), 
                           getHeightRecursive(node.getRight()));
    }
    
    public int getSize() {
        return size;
    }
    
    public void printTree() {
        printTreeRecursive(root, 0);
    }
    
    private void printTreeRecursive(TreeNode<T> node, int level) {
        if (node != null) {
            printTreeRecursive(node.getLeft(), level + 1);
            for (int i = 0; i < level; i++) {
                System.out.print("  ");
            }
            System.out.println(node.getValue() + " (" + node.getCount() + ")");
            printTreeRecursive(node.getRight(), level + 1);
        }
    }
}

// Tree node class
class TreeNode<T> {
    private T value;
    private TreeNode<T> left;
    private TreeNode<T> right;
    private int count;
    
    public TreeNode(T value) {
        this.value = value;
        this.left = null;
        this.right = null;
        this.count = 1;
    }
    
    // Getters and setters
    public T getValue() { return value; }
    public TreeNode<T> getLeft() { return left; }
    public TreeNode<T> getRight() { return right; }
    public int getCount() { return count; }
    
    public void setLeft(TreeNode<T> left) { this.left = left; }
    public void setRight(TreeNode<T> right) { this.right = right; }
    public void setCount(int count) { this.count = count; }
}

// Generic stack implementation
class GenericStack<T> {
    private final List<T> items;
    private int top;
    
    public GenericStack() {
        this.items = new ArrayList<>();
        this.top = -1;
    }
    
    public void push(T item) {
        items.add(item);
        top++;
    }
    
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.get(--top);
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.get(top);
    }
    
    public boolean isEmpty() {
        return top == -1;
    }
    
    public int size() {
        return top + 1;
    }
    
    @Override
    public String toString() {
        return "Stack" + items.subList(0, top + 1);
    }
}

// Custom exception for empty stack
class EmptyStackException extends RuntimeException {
    public EmptyStackException() {
        super("Stack is empty");
    }
}

// Generic queue implementation
class GenericQueue<T> {
    private final List<T> items;
    private int front;
    private int rear;
    private int size;
    private final int capacity;
    
    public GenericQueue() {
        this.capacity = 10;
        this.items = new ArrayList<>(capacity);
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    
    public void enqueue(T item) {
        if (isFull()) {
            throw new QueueFullException();
        }
        rear = (rear + 1) % capacity;
        items.add(item);
        size++;
    }
    
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T item = items.get(front);
        front = (front + 1) % capacity;
        size--;
        return item;
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return items.get(front);
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
    
    public int size() {
        return size;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Queue[");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (i > 0) sb.append(", ");
            sb.append(items.get(index));
        }
        sb.append("]");
        return sb.toString();
    }
}

// Custom exceptions
class QueueFullException extends RuntimeException {
    public QueueFullException() {
        super("Queue is full");
    }
}

class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Queue is empty");
    }
}

// Generic graph implementation
class GenericGraph<T> {
    private final Map<T, Set<T>> adjacencyList;
    
    public GenericGraph() {
        this.adjacencyList = new HashMap<>();
    }
    
    public void addVertex(T vertex) {
        adjacencyList.putIfAbsent(vertex, new HashSet<>());
    }
    
    public void addEdge(T from, T to) {
        adjacencyList.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        adjacencyList.computeIfAbsent(to, k -> new HashSet<>()).add(from);
    }
    
    public Set<T> getVertices() {
        return adjacencyList.keySet();
    }
    
    public Set<Edge<T>> getEdges() {
        Set<Edge<T>> edges = new HashSet<>();
        for (Map.Entry<T, Set<T>> entry : adjacencyList.entrySet()) {
            for (T neighbor : entry.getValue()) {
                edges.add(new Edge<>(entry.getKey(), neighbor));
            }
        }
        return edges;
    }
    
    public List<T> breadthFirstSearch(T start, T end) {
        Map<T, T> parent = new HashMap<>();
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();
        
        queue.add(start);
        parent.put(start, null);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            T current = queue.poll();
            
            if (current.equals(end)) {
                return reconstructPath(parent, start, end);
            }
            
            for (T neighbor : adjacencyList.getOrDefault(current, Collections.emptySet())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        
        return Collections.emptyList(); // No path found
    }
    
    public List<T> depthFirstSearch(T start, T end) {
        Map<T, T> parent = new HashMap<>();
        Set<T> visited = new HashSet<>();
        Stack<T> stack = new Stack<>();
        
        stack.push(start);
        parent.put(start, null);
        
        while (!stack.isEmpty()) {
            T current = stack.pop();
            
            if (current.equals(end)) {
                return reconstructPath(parent, start, end);
            }
            
            if (!visited.contains(current)) {
                visited.add(current);
                for (T neighbor : adjacencyList.getOrDefault(current, Collections.emptySet())) {
                    if (!visited.contains(neighbor)) {
                        parent.put(neighbor, current);
                        stack.push(neighbor);
                    }
                }
            }
        }
        
        return Collections.emptyList(); // No path found
    }
    
    private List<T> reconstructPath(Map<T, T> parent, T start, T end) {
        List<T> path = new LinkedList<>();
        T current = end;
        
        while (current != null) {
            path.add(0, current);
            current = parent.get(current);
        }
        
        Collections.reverse(path);
        return path;
    }
    
    public boolean isConnected() {
        if (adjacencyList.isEmpty()) {
            return true;
        }
        
        T start = adjacencyList.keySet().iterator().next();
        Set<T> visited = new HashSet<>();
        depthFirstSearchVisit(start, visited);
        
        return visited.size() == adjacencyList.size();
    }
    
    private void depthFirstSearchVisit(T vertex, Set<T> visited) {
        visited.add(vertex);
        for (T neighbor : adjacencyList.getOrDefault(vertex, Collections.emptySet())) {
            if (!visited.contains(neighbor)) {
                depthFirstSearchVisit(neighbor, visited);
            }
        }
    }
    
    public boolean hasCycle() {
        Set<T> visited = new HashSet<>();
        for (T vertex : adjacencyList.keySet()) {
            if (hasCycleUtil(vertex, visited, new HashSet<>())) {
                return true;
            }
        }
        return false;
    }
    
    private boolean hasCycleUtil(T vertex, Set<T> visited, Set<T> recursionStack) {
        visited.add(vertex);
        recursionStack.add(vertex);
        
        for (T neighbor : adjacencyList.getOrDefault(vertex, Collections.emptySet())) {
            if (!visited.contains(neighbor)) {
                if (hasCycleUtil(neighbor, visited, recursionStack)) {
                    return true;
                }
            } else if (recursionStack.contains(neighbor)) {
                return true;
            }
        }
        
        recursionStack.remove(vertex);
        return false;
    }
}

// Edge class for graph
class Edge<T> {
    private final T from;
    private final T to;
    
    public Edge(T from, T to) {
        this.from = from;
        this.to = to;
    }
    
    public T getFrom() { return from; }
    public T getTo() { return to; }
    
    @Override
    public String toString() {
        return from + " -> " + to;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge<?> edge = (Edge<?>) obj;
        return Objects.equals(from, edge.from) && Objects.equals(to, edge.to);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }
}

// Generic cache implementation
class GenericCache<K, V> {
    private final int maxSize;
    private final Map<K, CacheEntry<V>> cache;
    private int hits;
    private int misses;
    
    public GenericCache(int maxSize) {
        this.maxSize = maxSize;
        this.cache = new LinkedHashMap<>(maxSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, CacheEntry<V>> eldest) {
                return size() > maxSize;
            }
        };
        this.hits = 0;
        this.misses = 0;
    }
    
    public void put(K key, V value) {
        if (cache.size() >= maxSize) {
            // Evict oldest entry
            cache.remove(cache.keySet().iterator().next());
        }
        cache.put(key, new CacheEntry<>(value));
    }
    
    public V get(K key) {
        CacheEntry<V> entry = cache.get(key);
        if (entry != null) {
            hits++;
            return entry.getValue();
        } else {
            misses++;
            return null;
        }
    }
    
    public int size() {
        return cache.size();
    }
    
    public double getHitRate() {
        int total = hits + misses;
        return total == 0 ? 0.0 : (double) hits / total;
    }
    
    public int getMissCount() {
        return misses;
    }
    
    @Override
    public String toString() {
        return "Cache" + cache;
    }
}

// Cache entry wrapper
class CacheEntry<V> {
    private final V value;
    private final long timestamp;
    
    public CacheEntry(V value) {
        this.value = value;
        this.timestamp = System.currentTimeMillis();
    }
    
    public V getValue() { return value; }
    public long getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return value.toString();
    }
}

// Type-safe heterogeneous container
class TypeSafeContainer {
    private final Map<Class<?>, Object> items;
    
    public TypeSafeContainer() {
        this.items = new HashMap<>();
    }
    
    public <T> void put(T item) {
        items.put(item.getClass(), item);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> type) {
        return (T) items.get(type);
    }
    
    @Override
    public String toString() {
        return "TypeSafeContainer" + items.values();
    }
}

// Type-safe builder
class TypeSafeBuilder<T> {
    private final List<T> items;
    
    public TypeSafeBuilder() {
        this.items = new ArrayList<>();
    }
    
    public void add(T item) {
        items.add(item);
    }
    
    public TypeSafeList<T> build() {
        return new TypeSafeList<>(new ArrayList<>(items));
    }
}

// Type-safe list wrapper
class TypeSafeList<T> {
    private final List<T> items;
    
    public TypeSafeList(List<T> items) {
        this.items = Collections.unmodifiableList(items);
    }
    
    public T get(int index) {
        return items.get(index);
    }
    
    public int size() {
        return items.size();
    }
    
    @Override
    public String toString() {
        return items.toString();
    }
}
