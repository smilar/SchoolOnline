package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a teacher in the Online School system.
 */
public class Teacher {
    private static final int EXPERIENCED_THRESHOLD_YEARS = 5;

    private String id;
    private String name;
    private String email;
    private String department;
    private int yearsOfExperience;
    private final List<Course> courses;

    /**
     * Constructs a new Teacher with validated attributes.
     *
     * @param id                unique teacher identifier
     * @param name              teacher's full name
     * @param email             teacher's email address (must contain '@')
     * @param department        academic department
     * @param yearsOfExperience years of teaching experience (must be >= 0)
     */
    public Teacher(String id, String name, String email, String department, int yearsOfExperience) {
        setId(id);
        setName(name);
        setEmail(email);
        setDepartment(department);
        setYearsOfExperience(yearsOfExperience);
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the teacher's assigned course list if not already present.
     *
     * @param course the course to assign
     * @return true if the course was added, false if it was already assigned
     * @throws IllegalArgumentException if course is null
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (courses.contains(course)) {
            return false;
        }
        return courses.add(course);
    }

    /**
     * Removes a course from the teacher's assigned course list.
     *
     * @param course the course to remove
     * @return true if the course was found and removed, false otherwise
     */
    public boolean removeCourse(Course course) {
        if (course == null) {
            return false;
        }
        return courses.remove(course);
    }

    /**
     * Returns the number of courses currently assigned to this teacher.
     *
     * @return number of assigned courses
     */
    public int getCourseCount() {
        return courses.size();
    }

    /**
     * Checks whether the teacher is considered experienced (5 or more years).
     *
     * @return true if yearsOfExperience >= 5, false otherwise
     */
    public boolean isExperienced() {
        return yearsOfExperience >= EXPERIENCED_THRESHOLD_YEARS;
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
     * Returns the teacher's name.
     *
     * @return teacher name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the teacher's name.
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
     * Returns the teacher's email address.
     *
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets and validates the teacher's email address.
     *
     * @param email email containing '@'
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

    /**
     * Returns an unmodifiable view of the courses taught by this teacher.
     *
     * @return list of assigned courses
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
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

    @Override
    public String toString() {
        return String.format(
                "Teacher{id='%s', name='%s', email='%s', department='%s', yearsOfExperience=%d, courses=%d}",
                id, name, email, department, yearsOfExperience, courses.size());
    }
}
