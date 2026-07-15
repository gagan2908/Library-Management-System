package com.library;

/**
 * Base class representing a person.
 */
public class Person {
    private String name;

    /**
     * Constructs a Person object.
     *
     * @param name name of the person
     */
    public Person(String name) {
        setName(name);
    }

    /**
     * Returns the name of the person.
     *
     * @return person name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the person.
     *
     * @param name name to set
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }
}