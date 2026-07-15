package com.library;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for LibraryService.
 */
@DisplayName("Library Service Tests")
class LibraryServiceTest {

    private LibraryService libraryService;
    private Book book;

    @BeforeAll
    static void setUpBeforeAll() {
        System.out.println("Starting all LibraryService tests...");
    }

    @AfterAll
    static void tearDownAfterAll() {
        System.out.println("Completed all LibraryService tests.");
    }

    @BeforeEach
    void setUp() {
        libraryService = new LibraryService();
        book = new Book("B101", "Java Basics", "James Gosling", 3);
        libraryService.addBook(book);
    }

    @AfterEach
    void tearDown() {
        libraryService = null;
        book = null;
    }

    @Test
    @DisplayName("TC-001: Add valid book successfully")
    void testAddBook_ValidBook() {
        Book newBook = new Book("B102", "DBMS", "Korth", 2);
        libraryService.addBook(newBook);
        assertEquals(2, libraryService.getBookCount());
    }

    @Test
    @DisplayName("TC-002: Add duplicate book throws exception")
    void testAddBook_DuplicateBookId() {
        Book duplicateBook = new Book("B101", "Another Java", "Author", 1);
        assertThrows(IllegalArgumentException.class, () -> libraryService.addBook(duplicateBook));
    }

    @Test
    @DisplayName("TC-003: Issue available book successfully")
    void testIssueBook_Valid() {
        libraryService.issueBook("B101", "Gagan", LocalDate.now());
        assertTrue(libraryService.isBookIssued("B101"));
        assertEquals(2, libraryService.searchBookById("B101").getQuantity());
    }

    @Test
    @DisplayName("TC-004: Issue unavailable book throws exception")
    void testIssueBook_NotFound() {
        assertThrows(NoSuchElementException.class,
                () -> libraryService.issueBook("B999", "Gagan", LocalDate.now()));
    }

    @Test
    @DisplayName("TC-005: Issue last available copy")
    void testIssueBook_LastAvailableCopy() {
        Book singleCopyBook = new Book("B200", "CN", "Tanenbaum", 1);
        libraryService.addBook(singleCopyBook);

        libraryService.issueBook("B200", "Aman", LocalDate.now());

        assertAll(
                () -> assertTrue(libraryService.isBookIssued("B200")),
                () -> assertEquals(0, libraryService.searchBookById("B200").getQuantity())
        );
    }

    @Test
    @DisplayName("TC-006: Return issued book on time gives zero fine")
    void testReturnBook_OnTime() {
        LocalDate issueDate = LocalDate.of(2025, 4, 1);
        LocalDate returnDate = LocalDate.of(2025, 4, 5);

        libraryService.issueBook("B101", "Gagan", issueDate);
        double fine = libraryService.returnBook("B101", returnDate);

        assertEquals(0.0, fine);
        assertFalse(libraryService.isBookIssued("B101"));
    }

    @Test
    @DisplayName("TC-007: Return non-issued book throws exception")
    void testReturnBook_NotIssued() {
        assertThrows(IllegalStateException.class,
                () -> libraryService.returnBook("B101", LocalDate.now()));
    }

    @Test
    @DisplayName("TC-008: Return on exact due date gives zero fine")
    void testReturnBook_OnExactDueDate() {
        LocalDate issueDate = LocalDate.of(2025, 4, 1);
        LocalDate returnDate = LocalDate.of(2025, 4, 8);

        libraryService.issueBook("B101", "Gagan", issueDate);
        double fine = libraryService.returnBook("B101", returnDate);

        assertEquals(0.0, fine);
    }

    @Test
    @DisplayName("TC-009: Search existing book by ID")
    void testSearchBookById_Existing() {
        Book found = libraryService.searchBookById("B101");
        assertNotNull(found);
        assertEquals("Java Basics", found.getTitle());
    }

    @Test
    @DisplayName("TC-010: Search with empty title throws exception")
    void testSearchBookByTitle_Empty() {
        assertThrows(IllegalArgumentException.class,
                () -> libraryService.searchBookByTitle(""));
    }

    @Test
    @DisplayName("TC-011: Fine for delayed return")
    void testCalculateFine_DelayedReturn() {
        LocalDate dueDate = LocalDate.of(2025, 4, 8);
        LocalDate returnDate = LocalDate.of(2025, 4, 11);

        double fine = libraryService.calculateFine(dueDate, returnDate);

        assertEquals(15.0, fine);
        assertNotEquals(10.0, fine);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5})
    @DisplayName("TC-012: Fine calculation for multiple delay values")
    void testCalculateFine_Parameterized(int lateDays) {
        LocalDate dueDate = LocalDate.of(2025, 4, 8);
        LocalDate returnDate = dueDate.plusDays(lateDays);

        double fine = libraryService.calculateFine(dueDate, returnDate);

        assertEquals(lateDays * 5.0, fine);
    }

    @ParameterizedTest
    @MethodSource("provideValidBooks")
    @DisplayName("TC-013: Add multiple books using MethodSource")
    void testAddBook_MethodSource(Book newBook) {
        LibraryService tempService = new LibraryService();
        tempService.addBook(newBook);
        assertEquals(1, tempService.getBookCount());
    }

    static Stream<Book> provideValidBooks() {
        return Stream.of(
                new Book("B300", "OS", "Galvin", 1),
                new Book("B301", "DAA", "Cormen", 2)
        );
    }

    @Test
    @DisplayName("TC-014: Null book addition throws exception")
    void testAddBook_NullBook() {
        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(null));
    }

    @Test
    @DisplayName("TC-015: Return date before issue date throws exception")
    void testReturnBook_InvalidDate() {
        LocalDate issueDate = LocalDate.of(2025, 4, 10);
        LocalDate returnDate = LocalDate.of(2025, 4, 5);

        libraryService.issueBook("B101", "Gagan", issueDate);

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.returnBook("B101", returnDate));
    }

    @Test
    @DisplayName("TC-016: Search non-existing book returns null")
    void testSearchBookById_NotFound() {
        Book result = libraryService.searchBookById("B999");
        assertNull(result);
    }

    @Disabled("Example disabled test as required by assignment")
    @Test
    @DisplayName("TC-017: Disabled example test")
    void testDisabledExample() {
        fail("This test is intentionally disabled.");
    }
}