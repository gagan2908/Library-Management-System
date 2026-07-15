package com.library;

import java.time.LocalDate;

/**
 * Interface for fine calculation.
 */
public interface FineCalculable {
    /**
     * Calculates fine based on due date and return date.
     *
     * @param dueDate    due date
     * @param returnDate return date
     * @return fine amount
     */
    double calculateFine(LocalDate dueDate, LocalDate returnDate);
}