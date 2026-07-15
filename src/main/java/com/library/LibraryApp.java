package com.library;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Library Management System.
 */
public class LibraryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryService libraryService = new LibraryService();

    public static void main(String[] args) {
        showOpeningScreen();
        preloadBooks();
        runMenu();
    }

    /**
     * Shows required opening screen.
     */
    public static void showOpeningScreen() {
        System.out.println("--------------------------------------------------");
        System.out.println("           LIBRARY MANAGEMENT SYSTEM");
        System.out.println("--------------------------------------------------");
        System.out.println("Student Name : Gaganpreet Singh");
        System.out.println("SAP ID       : 590014107");
        System.out.println("Roll Number  : 24010110767");
        System.out.println("Application  : Library Management System v1.0");
        System.out.println("--------------------------------------------------");
    }

    /**
     * Adds some sample books for demonstration.
     */
    public static void preloadBooks() {
        try {
            libraryService.addBook(new Book("B101", "Java Basics", "James Gosling", 3));
            libraryService.addBook(new Book("B102", "Data Structures", "Mark Allen", 2));
            libraryService.addBook(new Book("B103", "Operating Systems", "Galvin", 1));
        } catch (Exception e) {
            System.out.println("Preload error: " + e.getMessage());
        }
    }

    /**
     * Runs the menu loop.
     */
    public static void runMenu() {
        int choice;

        do {
            showMenu();
            choice = getIntegerInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addBookFeature();
                case 2 -> issueBookFeature();
                case 3 -> returnBookFeature();
                case 4 -> searchBookFeature();
                case 5 -> generateFineFeature();
                case 6 -> viewAllBooksFeature();
                case 7 -> System.out.println("Exiting application. Thank you.");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
    }

    /**
     * Displays the menu.
     */
    public static void showMenu() {
        System.out.println();
        System.out.println("========= LIBRARY MANAGEMENT SYSTEM =========");
        System.out.println("1. Add Book");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. Search Book");
        System.out.println("5. Generate Fine");
        System.out.println("6. View All Books");
        System.out.println("7. Exit");
    }

    private static void addBookFeature() {
        try {
            System.out.print("Enter Book ID: ");
            String bookId = scanner.nextLine();

            System.out.print("Enter Title: ");
            String title = scanner.nextLine();

            System.out.print("Enter Author: ");
            String author = scanner.nextLine();

            int quantity = getIntegerInput("Enter Quantity: ");

            Book book = new Book(bookId, title, author, quantity);
            libraryService.addBook(book);
            System.out.println("Book added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void issueBookFeature() {
        try {
            System.out.print("Enter Book ID to issue: ");
            String bookId = scanner.nextLine();

            System.out.print("Enter Student Name: ");
            String studentName = scanner.nextLine();

            LocalDate issueDate = LocalDate.now();
            libraryService.issueBook(bookId, studentName, issueDate);
            System.out.println("Book issued successfully on " + issueDate);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBookFeature() {
        try {
            System.out.print("Enter Book ID to return: ");
            String bookId = scanner.nextLine();

            LocalDate returnDate = LocalDate.now();
            double fine = libraryService.returnBook(bookId, returnDate);
            System.out.println("Book returned successfully.");
            System.out.println("Fine Amount: Rs. " + fine);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBookFeature() {
        try {
            System.out.println("1. Search by ID");
            System.out.println("2. Search by Title");
            int option = getIntegerInput("Choose option: ");

            Book book = null;

            if (option == 1) {
                System.out.print("Enter Book ID: ");
                String bookId = scanner.nextLine();
                book = libraryService.searchBookById(bookId);
            } else if (option == 2) {
                System.out.print("Enter Book Title: ");
                String title = scanner.nextLine();
                book = libraryService.searchBookByTitle(title);
            } else {
                System.out.println("Invalid option.");
                return;
            }

            if (book != null) {
                System.out.println("Book Found:");
                System.out.println(book);
            } else {
                System.out.println("Book not found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void generateFineFeature() {
        try {
            System.out.print("Enter due date (YYYY-MM-DD): ");
            LocalDate dueDate = LocalDate.parse(scanner.nextLine());

            System.out.print("Enter return date (YYYY-MM-DD): ");
            LocalDate returnDate = LocalDate.parse(scanner.nextLine());

            double fine = libraryService.calculateFine(dueDate, returnDate);
            System.out.println("Calculated Fine: Rs. " + fine);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllBooksFeature() {
        List<Book> books = libraryService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("Available Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static int getIntegerInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a valid integer.");
                scanner.nextLine();
            }
        }
    }
}