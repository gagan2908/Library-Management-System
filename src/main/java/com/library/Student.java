package com.library;

/**
 * Student class inheriting from Person.
 */
public class Student extends Person {
    private String studentId;

    /**
     * Constructs a Student object.
     *
     * @param name      student name
     * @param studentId student id
     */
    public Student(String name, String studentId) {
        super(name);
        setStudentId(studentId);
    }

    /**
     * Returns student id.
     *
     * @return student id
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Sets student id.
     *
     * @param studentId student id to set
     */
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.studentId = studentId.trim();
    }
}