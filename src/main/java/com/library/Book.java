package com.library;

/**
 * Book class representing a library book.
 */
public class Book {
    private String bookId;
    private String title;
    private String author;
    private int quantity;

    /**
     * Constructs a Book object.
     *
     * @param bookId   unique book id
     * @param title    book title
     * @param author   author name
     * @param quantity quantity available
     */
    public Book(String bookId, String title, String author, int quantity) {
        setBookId(bookId);
        setTitle(title);
        setAuthor(author);
        setQuantity(quantity);
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        this.bookId = bookId.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }
        this.author = author.trim();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    /**
     * Returns book details as string.
     *
     * @return book details
     */
    @Override
    public String toString() {
        return "Book ID: " + bookId +
                ", Title: " + title +
                ", Author: " + author +
                ", Quantity: " + quantity;
    }
}