package com.bootcamp.onlineschool.model;

import java.util.Objects;

/**
 * Represents a teacher in the Online School system.
 */
public class Teacher {
    private String id;
    private String name;
    private String email;
    private String department;
    private int yearsOfExperience;

    /**
     * Constructs a Teacher with default department ("General") and 0 years of experience.
     *
     * @param id    unique teacher identifier
     * @param name  teacher full name
     * @param email valid email address containing '@'
     */
    public Teacher(String id, String name, String email) {
        this(id, name, email, "General", 0);
    }

    /**
     * Constructs a Teacher with full validated details.
     *
     * @param id                unique teacher identifier
     * @param name              teacher full name
     * @param email             valid email address containing '@'
     * @param department        academic department name
     * @param yearsOfExperience non-negative years of teaching experience
     */
    public Teacher(String id, String name, String email, String department, int yearsOfExperience) {
        setId(id);
        setName(name);
        setEmail(email);
        setDepartment(department);
        setYearsOfExperience(yearsOfExperience);
    }

    /**
     * Returns the teacher ID.
     *
     * @return teacher ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the teacher ID.
     *
     * @param id non-null, non-blank identifier
     */
    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Teacher ID cannot be null or blank");
        }
        this.id = id.trim();
    }

    /**
     * Returns the teacher name.
     *
     * @return teacher name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the teacher name.
     *
     * @param name non-null, non-blank name
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Teacher name cannot be null or blank");
        }
        this.name = name.trim();
    }

    /**
     * Returns the teacher email address.
     *
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the teacher email address after validating format.
     *
     * @param email non-null email containing '@'
     */
    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address: must contain '@'");
        }
        this.email = email.trim();
    }

    /**
     * Returns the teacher's academic department.
     *
     * @return department name
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the teacher's academic department.
     *
     * @param department non-null, non-blank department name
     */
    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be null or blank");
        }
        this.department = department.trim();
    }

    /**
     * Returns the teacher's years of experience.
     *
     * @return years of experience
     */
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    /**
     * Sets the teacher's years of experience.
     *
     * @param yearsOfExperience non-negative integer
     */
    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String toString() {
        return String.format(
                "Teacher{id='%s', name='%s', email='%s', department='%s', yearsOfExperience=%d}",
                id, name, email, department, yearsOfExperience);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Teacher teacher = (Teacher) o;
        return Objects.equals(id, teacher.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}