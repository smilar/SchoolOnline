package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A teacher who belongs to a department and teaches courses.
 */
public class Teacher extends User {
    private String department;
    private final List<Course> coursesTaught = new ArrayList<>();

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        setDepartment(department);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be null or empty");
        }
        this.department = department;
    }

    /**
     * Assigns a course to this teacher.
     *
     * @param course the course to teach
     * @return true if assigned, false if already teaching it
     * @throws IllegalArgumentException if course is null
     */
    public boolean assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (coursesTaught.contains(course)) {
            return false;
        }
        coursesTaught.add(course);
        return true;
    }

    /**
     * Removes a course by ID.
     *
     * @param courseId the ID of the course to remove
     * @return true if removed, false if the teacher wasn't teaching it
     */
    public boolean removeCourse(String courseId) {
        return coursesTaught.removeIf(c -> c.getCourseId().equals(courseId));
    }

    /**
     * @return a read-only view of the courses taught
     */
    public List<Course> getCoursesTaught() {
        return Collections.unmodifiableList(coursesTaught);
    }

    @Override
    public String toString() {
        return String.format("Teacher{id='%s', name='%s', email='%s', department='%s', courses=%d}",
                getId(), getName(), getEmail(), department, coursesTaught.size());
    }
}