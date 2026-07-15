package com.library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Service class handling library operations.
 */
public class LibraryService implements FineCalculable {
    private static final double FINE_PER_DAY = 5.0;
    private static final int ALLOWED_DAYS = 7;

    private final List<Book> books;
    private final Map<String, String> issuedBooks;
    private final Map<String, LocalDate> issueDates;

    /**
     * Constructs LibraryService object.
     */
    public LibraryService() {
        books = new ArrayList<>();
        issuedBooks = new HashMap<>();
        issueDates = new HashMap<>();
    }

    /**
     * Adds a new book to the library.
     *
     * @param book book object
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }

        if (searchBookById(book.getBookId()) != null) {
            throw new IllegalArgumentException("Book with same ID already exists.");
        }

        books.add(book);
    }

    /**
     * Issues a book to a student.
     *
     * @param bookId     book id
     * @param studentName student name
     * @param issueDate  date of issue
     */
    public void issueBook(String bookId, String studentName, LocalDate issueDate) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (issueDate == null) {
            throw new IllegalArgumentException("Issue date cannot be null.");
        }

        Book book = searchBookById(bookId);
        if (book == null) {
            throw new NoSuchElementException("Book not found.");
        }
        if (book.getQuantity() <= 0) {
            throw new IllegalStateException("Book not available for issue.");
        }
        if (issuedBooks.containsKey(bookId)) {
            throw new IllegalStateException("Book is already issued.");
        }

        book.setQuantity(book.getQuantity() - 1);
        issuedBooks.put(bookId, studentName.trim());
        issueDates.put(bookId, issueDate);
    }

    /**
     * Returns a book and calculates fine if any.
     *
     * @param bookId     book id
     * @param returnDate return date
     * @return fine amount
     */
    public double returnBook(String bookId, LocalDate returnDate) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        if (returnDate == null) {
            throw new IllegalArgumentException("Return date cannot be null.");
        }
        if (!issuedBooks.containsKey(bookId)) {
            throw new IllegalStateException("Book was not issued.");
        }

        LocalDate issueDate = issueDates.get(bookId);
        if (returnDate.isBefore(issueDate)) {
            throw new IllegalArgumentException("Return date cannot be before issue date.");
        }

        LocalDate dueDate = issueDate.plusDays(ALLOWED_DAYS);
        double fine = calculateFine(dueDate, returnDate);

        Book book = searchBookById(bookId);
        if (book != null) {
            book.setQuantity(book.getQuantity() + 1);
        }

        issuedBooks.remove(bookId);
        issueDates.remove(bookId);

        return fine;
    }

    /**
     * Searches a book by its ID.
     *
     * @param bookId book id
     * @return matching book or null
     */
    public Book searchBookById(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }

        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId.trim())) {
                return book;
            }
        }
        return null;
    }

    /**
     * Searches a book by title.
     *
     * @param title book title
     * @return matching book or null
     */
    public Book searchBookByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                return book;
            }
        }
        return null;
    }

    /**
     * Calculates fine for late return.
     *
     * @param dueDate    due date
     * @param returnDate return date
     * @return fine amount
     */
    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (dueDate == null || returnDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }

        if (!returnDate.isAfter(dueDate)) {
            return 0.0;
        }

        long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return lateDays * FINE_PER_DAY;
    }

    /**
     * Returns total number of books.
     *
     * @return count of books
     */
    public int getBookCount() {
        return books.size();
    }

    /**
     * Returns true if a book is issued.
     *
     * @param bookId book id
     * @return true if issued, else false
     */
    public boolean isBookIssued(String bookId) {
        return issuedBooks.containsKey(bookId);
    }

    /**
     * Returns all books.
     *
     * @return list of books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}