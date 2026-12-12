
package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {

    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("CS101", "Intro to Java", 3);
    }

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        assertEquals("CS101", course.getCourseId());
        assertEquals("Intro to Java", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should update name and credits")
    public void testSetters() {
        course.setName("Advanced Java");
        course.setCredits(4);

        assertEquals("Advanced Java", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should reject invalid credits")
    public void testInvalidCredits() {
        assertThrows(IllegalArgumentException.class, () -> course.setCredits(0));
        assertThrows(IllegalArgumentException.class, () -> course.setCredits(-3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS102", "Bad", 0));
    }

    @Test
    @DisplayName("Should reject null or blank ID and name")
    public void testInvalidIdAndName() {
        assertThrows(IllegalArgumentException.class, () -> new Course(null, "Name", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("  ", "Name", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS103", null, 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS103", "", 3));
    }

    @Test
    @DisplayName("Should compare courses by ID")
    public void testEqualsAndHashCode() {
        Course same = new Course("CS101", "Different Name", 5);
        Course other = new Course("CS102", "Intro to Java", 3);

        assertEquals(course, same);
        assertEquals(course.hashCode(), same.hashCode());
        assertNotEquals(course, other);
        assertNotEquals(course, null);
    }

    @Test
    @DisplayName("Should generate correct toString")
    public void testToString() {
        String result = course.toString();

        assertTrue(result.contains("CS101"));
        assertTrue(result.contains("Intro to Java"));
        assertTrue(result.contains("credits=3"));
    }
}