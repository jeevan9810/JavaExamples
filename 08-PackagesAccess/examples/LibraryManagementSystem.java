/**
 * LibraryManagementSystem - Comprehensive library system demonstrating packages and access control
 * 
 * This program demonstrates:
 * - Package organization and structure
 * - Access control across package boundaries
 * - Proper encapsulation with access modifiers
 * - Import statements and static imports
 * - Interface-based design
 * - Package-private implementation details
 */

package com.javaexamples.packages.examples;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Scanner;
import static java.lang.System.out;

// Public interface for library operations
interface LibraryOperations {
    boolean addBook(Book book);
    boolean removeBook(String isbn);
    Book findBook(String isbn);
    List<Book> getAllBooks();
    boolean borrowBook(String isbn, String memberId);
    boolean returnBook(String isbn);
}

// Public interface for member operations
interface MemberOperations {
    boolean addMember(Member member);
    boolean removeMember(String memberId);
    Member findMember(String memberId);
    List<Member> getAllMembers();
}

// Public class representing a book
class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;
    private Date dueDate;
    private String borrowedBy;
    
    public Book(String isbn, String title, String author) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        
        this.isbn = isbn.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.isAvailable = true;
        this.dueDate = null;
        this.borrowedBy = null;
    }
    
    // Public getters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public Date getDueDate() { return dueDate; }
    public String getBorrowedBy() { return borrowedBy; }
    
    // Package-private methods for library internal use
    void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    
    void setBorrowedBy(String memberId) {
        this.borrowedBy = memberId;
    }
    
    // Public methods
    public boolean borrow(String memberId) {
        if (!isAvailable) {
            return false;
        }
        
        this.isAvailable = false;
        this.borrowedBy = memberId;
        // Set due date to 14 days from now
        this.dueDate = new Date(System.currentTimeMillis() + 14L * 24 * 60 * 60 * 1000);
        return true;
    }
    
    public boolean returnBook() {
        if (isAvailable) {
            return false;
        }
        
        this.isAvailable = true;
        this.borrowedBy = null;
        this.dueDate = null;
        return true;
    }
    
    @Override
    public String toString() {
        return String.format("Book[ISBN=%s, Title=%s, Author=%s, Available=%s]",
                           isbn, title, author, isAvailable ? "Yes" : "No");
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }
    
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}

// Public class representing a library member
class Member {
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private List<String> borrowedBooks;
    
    public Member(String memberId, String name, String email, String phone) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        this.memberId = memberId.trim();
        this.name = name.trim();
        this.email = email;
        this.phone = phone;
        this.borrowedBooks = new ArrayList<>();
    }
    
    // Public getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<String> getBorrowedBooks() { return new ArrayList<>(borrowedBooks); }
    
    // Public setters
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    
    // Package-private methods for library internal use
    void borrowBook(String isbn) {
        if (!borrowedBooks.contains(isbn)) {
            borrowedBooks.add(isbn);
        }
    }
    
    void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }
    
    @Override
    public String toString() {
        return String.format("Member[ID=%s, Name=%s, Email=%s, Books=%d]",
                           memberId, name, email, borrowedBooks.size());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Member member = (Member) obj;
        return memberId.equals(member.memberId);
    }
    
    @Override
    public int hashCode() {
        return memberId.hashCode();
    }
}

// Package-private utility class for validation
class LibraryValidator {
    static boolean isValidIsbn(String isbn) {
        return isbn != null && isbn.trim().length() >= 10;
    }
    
    static boolean isValidMemberId(String memberId) {
        return memberId != null && memberId.trim().matches("M\\d{4}");
    }
    
    static boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
}

// Package-private class for library statistics
class LibraryStatistics {
    private int totalBooks;
    private int availableBooks;
    private int borrowedBooks;
    private int totalMembers;
    
    public LibraryStatistics(int totalBooks, int availableBooks, int borrowedBooks, int totalMembers) {
        this.totalBooks = totalBooks;
        this.availableBooks = availableBooks;
        this.borrowedBooks = borrowedBooks;
        this.totalMembers = totalMembers;
    }
    
    public void displayStatistics() {
        out.println("\n=== Library Statistics ===");
        out.println("Total Books: " + totalBooks);
        out.println("Available Books: " + availableBooks);
        out.println("Borrowed Books: " + borrowedBooks);
        out.println("Total Members: " + totalMembers);
        out.println("Availability Rate: " + 
                   String.format("%.1f%%", (double) availableBooks / totalBooks * 100));
        out.println("========================\n");
    }
}

// Public main library class implementing interfaces
public class LibraryManagementSystem implements LibraryOperations, MemberOperations {
    
    // Private fields - encapsulation
    private final List<Book> books;
    private final List<Member> members;
    private final String libraryName;
    
    // Public constructor
    public LibraryManagementSystem(String libraryName) {
        if (libraryName == null || libraryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Library name cannot be empty");
        }
        
        this.libraryName = libraryName.trim();
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        
        out.println("Library Management System initialized: " + this.libraryName);
    }
    
    // LibraryOperations implementation
    @Override
    public boolean addBook(Book book) {
        if (book == null) {
            out.println("Cannot add null book");
            return false;
        }
        
        if (findBook(book.getIsbn()) != null) {
            out.println("Book with ISBN " + book.getIsbn() + " already exists");
            return false;
        }
        
        books.add(book);
        out.println("Book added: " + book.getTitle());
        return true;
    }
    
    @Override
    public boolean removeBook(String isbn) {
        if (!LibraryValidator.isValidIsbn(isbn)) {
            out.println("Invalid ISBN format");
            return false;
        }
        
        Book book = findBook(isbn);
        if (book == null) {
            out.println("Book with ISBN " + isbn + " not found");
            return false;
        }
        
        if (!book.isAvailable()) {
            out.println("Cannot remove book - currently borrowed");
            return false;
        }
        
        books.remove(book);
        out.println("Book removed: " + book.getTitle());
        return true;
    }
    
    @Override
    public Book findBook(String isbn) {
        if (!LibraryValidator.isValidIsbn(isbn)) {
            return null;
        }
        
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
    
    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
    
    @Override
    public boolean borrowBook(String isbn, String memberId) {
        if (!LibraryValidator.isValidIsbn(isbn) || !LibraryValidator.isValidMemberId(memberId)) {
            out.println("Invalid ISBN or Member ID format");
            return false;
        }
        
        Book book = findBook(isbn);
        if (book == null) {
            out.println("Book not found");
            return false;
        }
        
        Member member = findMember(memberId);
        if (member == null) {
            out.println("Member not found");
            return false;
        }
        
        if (!book.borrow(memberId)) {
            out.println("Book is not available");
            return false;
        }
        
        member.borrowBook(isbn);
        out.println("Book borrowed: " + book.getTitle() + " by " + member.getName());
        return true;
    }
    
    @Override
    public boolean returnBook(String isbn) {
        if (!LibraryValidator.isValidIsbn(isbn)) {
            out.println("Invalid ISBN format");
            return false;
        }
        
        Book book = findBook(isbn);
        if (book == null) {
            out.println("Book not found");
            return false;
        }
        
        if (!book.returnBook()) {
            out.println("Book is already available");
            return false;
        }
        
        String memberId = book.getBorrowedBy();
        if (memberId != null) {
            Member member = findMember(memberId);
            if (member != null) {
                member.returnBook(isbn);
            }
        }
        
        out.println("Book returned: " + book.getTitle());
        return true;
    }
    
    // MemberOperations implementation
    @Override
    public boolean addMember(Member member) {
        if (member == null) {
            out.println("Cannot add null member");
            return false;
        }
        
        if (findMember(member.getMemberId()) != null) {
            out.println("Member with ID " + member.getMemberId() + " already exists");
            return false;
        }
        
        members.add(member);
        out.println("Member added: " + member.getName());
        return true;
    }
    
    @Override
    public boolean removeMember(String memberId) {
        if (!LibraryValidator.isValidMemberId(memberId)) {
            out.println("Invalid Member ID format");
            return false;
        }
        
        Member member = findMember(memberId);
        if (member == null) {
            out.println("Member not found");
            return false;
        }
        
        if (!member.getBorrowedBooks().isEmpty()) {
            out.println("Cannot remove member - has borrowed books");
            return false;
        }
        
        members.remove(member);
        out.println("Member removed: " + member.getName());
        return true;
    }
    
    @Override
    public Member findMember(String memberId) {
        if (!LibraryValidator.isValidMemberId(memberId)) {
            return null;
        }
        
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
    
    @Override
    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }
    
    // Public utility methods
    public void displayAllBooks() {
        out.println("\n=== All Books ===");
        if (books.isEmpty()) {
            out.println("No books in library");
        } else {
            for (Book book : books) {
                out.println(book);
                if (!book.isAvailable()) {
                    out.println("  Borrowed by: " + book.getBorrowedBy());
                    out.println("  Due date: " + book.getDueDate());
                }
            }
        }
        out.println("================\n");
    }
    
    public void displayAllMembers() {
        out.println("\n=== All Members ===");
        if (members.isEmpty()) {
            out.println("No members in library");
        } else {
            for (Member member : members) {
                out.println(member);
                if (!member.getBorrowedBooks().isEmpty()) {
                    out.println("  Borrowed books: " + member.getBorrowedBooks());
                }
            }
        }
        out.println("==================\n");
    }
    
    public void displayStatistics() {
        int availableBooks = 0;
        int borrowedBooks = 0;
        
        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }
        
        LibraryStatistics stats = new LibraryStatistics(
            books.size(), availableBooks, borrowedBooks, members.size());
        stats.displayStatistics();
    }
    
    public String getLibraryName() {
        return libraryName;
    }
    
    // Package-private method for internal use
    void initializeWithSampleData() {
        // Add sample books
        addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch"));
        addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin"));
        addBook(new Book("978-0201633610", "Design Patterns", "Gang of Four"));
        addBook(new Book("978-0321125217", "Refactoring", "Martin Fowler"));
        addBook(new Book("978-0132350884", "The Pragmatic Programmer", "Andrew Hunt"));
        
        // Add sample members
        addMember(new Member("M0001", "John Doe", "john@email.com", "555-0101"));
        addMember(new Member("M0002", "Jane Smith", "jane@email.com", "555-0102"));
        addMember(new Member("M0003", "Bob Johnson", "bob@email.com", "555-0103"));
        
        out.println("Sample data initialized");
    }
    
    // Main method with interactive menu
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        out.println("=== Library Management System ===");
        out.print("Enter library name: ");
        String libraryName = scanner.nextLine();
        
        LibraryManagementSystem library = new LibraryManagementSystem(libraryName);
        
        // Initialize with sample data
        library.initializeWithSampleData();
        
        boolean running = true;
        while (running) {
            displayMenu();
            
            try {
                int choice = getIntInput(scanner, "Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        library.addNewBook(scanner);
                        break;
                    case 2:
                        library.addNewMember(scanner);
                        break;
                    case 3:
                        library.borrowBookInteractive(scanner);
                        break;
                    case 4:
                        library.returnBookInteractive(scanner);
                        break;
                    case 5:
                        library.findBookInteractive(scanner);
                        break;
                    case 6:
                        library.findMemberInteractive(scanner);
                        break;
                    case 7:
                        library.displayAllBooks();
                        break;
                    case 8:
                        library.displayAllMembers();
                        break;
                    case 9:
                        library.displayStatistics();
                        break;
                    case 0:
                        running = false;
                        out.println("Thank you for using Library Management System!");
                        break;
                    default:
                        out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }
            
            if (running) {
                out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        out.println("\n--- Library Management Menu ---");
        out.println("1. Add New Book");
        out.println("2. Add New Member");
        out.println("3. Borrow Book");
        out.println("4. Return Book");
        out.println("5. Find Book");
        out.println("6. Find Member");
        out.println("7. Display All Books");
        out.println("8. Display All Members");
        out.println("9. Display Statistics");
        out.println("0. Exit");
        out.print("Your choice: ");
    }
    
    private void addNewBook(Scanner scanner) {
        out.println("\n--- Add New Book ---");
        out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        
        out.print("Enter Title: ");
        String title = scanner.nextLine();
        
        out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        try {
            Book book = new Book(isbn, title, author);
            addBook(book);
        } catch (IllegalArgumentException e) {
            out.println("Error adding book: " + e.getMessage());
        }
    }
    
    private void addNewMember(Scanner scanner) {
        out.println("\n--- Add New Member ---");
        out.print("Enter Member ID (format M####): ");
        String memberId = scanner.nextLine();
        
        out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        try {
            Member member = new Member(memberId, name, email, phone);
            addMember(member);
        } catch (IllegalArgumentException e) {
            out.println("Error adding member: " + e.getMessage());
        }
    }
    
    private void borrowBookInteractive(Scanner scanner) {
        out.println("\n--- Borrow Book ---");
        out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        
        out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        
        borrowBook(isbn, memberId);
    }
    
    private void returnBookInteractive(Scanner scanner) {
        out.println("\n--- Return Book ---");
        out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        
        returnBook(isbn);
    }
    
    private void findBookInteractive(Scanner scanner) {
        out.println("\n--- Find Book ---");
        out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        
        Book book = findBook(isbn);
        if (book != null) {
            out.println("Book found: " + book);
            if (!book.isAvailable()) {
                out.println("Borrowed by: " + book.getBorrowedBy());
                out.println("Due date: " + book.getDueDate());
            }
        } else {
            out.println("Book not found");
        }
    }
    
    private void findMemberInteractive(Scanner scanner) {
        out.println("\n--- Find Member ---");
        out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        
        Member member = findMember(memberId);
        if (member != null) {
            out.println("Member found: " + member);
            if (!member.getBorrowedBooks().isEmpty()) {
                out.println("Borrowed books: " + member.getBorrowedBooks());
            }
        } else {
            out.println("Member not found");
        }
    }
    
    private static int getIntInput(Scanner scanner, String prompt) {
        out.print(prompt);
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                out.print("Please enter a valid number: ");
            }
        }
    }
}
