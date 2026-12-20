
package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        Course course = new Course("CS101", "Java", 3);

        assertEquals("CS101", course.getCourseId());
        assertEquals("Java", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should update course information")
    public void testCourseSetters() {
        Course course = new Course("CS101", "Java", 3);

        course.setCourseId("CS102");
        course.setName("Spring Boot");
        course.setCredits(4);

        assertEquals("CS102", course.getCourseId());
        assertEquals("Spring Boot", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        Course course = new Course("CS101", "Java", 3);

        String result = course.toString();

        assertTrue(result.contains("CS101"));
        assertTrue(result.contains("Java"));
        assertTrue(result.contains("3"));
    }

    @Test
    @DisplayName("Should compare courses by course ID")
    public void testEqualsAndHashCode() {
        Course course1 = new Course("CS101", "Java", 3);
        Course course2 = new Course("CS101", "Advanced Java", 4);
        Course course3 = new Course("CS102", "Java", 3);

        assertEquals(course1, course2);
        assertNotEquals(course1, course3);
        assertEquals(course1.hashCode(), course2.hashCode());
    }
}
