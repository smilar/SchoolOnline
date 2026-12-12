package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    private Teacher teacher;
    private Course java;

    @BeforeEach
    public void setUp() {
        teacher = new Teacher("TCH001", "Dr. Smith", "smith@school.edu", "Computer Science");
        java = new Course("CS101", "Intro to Java", 3);
    }

    @Test
    @DisplayName("Should create teacher with valid data")
    public void testTeacherCreation() {
        assertEquals("TCH001", teacher.getId());
        assertEquals("Dr. Smith", teacher.getName());
        assertEquals("smith@school.edu", teacher.getEmail());
        assertEquals("Computer Science", teacher.getDepartment());
        assertEquals("Teacher", teacher.getRole());
        assertTrue(teacher.getCoursesTaught().isEmpty());
    }

    @Test
    @DisplayName("Should reject invalid department, ID and name")
    public void testInvalidFields() {
        assertThrows(IllegalArgumentException.class, () -> teacher.setDepartment(" "));
        assertThrows(IllegalArgumentException.class, () -> teacher.setDepartment(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Teacher("", "Name", "a@school.edu", "Math"));
        assertThrows(IllegalArgumentException.class,
                () -> new Teacher("TCH002", null, "a@school.edu", "Math"));
    }

    @Test
    @DisplayName("Should assign a course and prevent duplicates")
    public void testAssignCourse() {
        assertTrue(teacher.assignCourse(java));
        assertFalse(teacher.assignCourse(new Course("CS101", "Intro to Java", 3)));
        assertEquals(1, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should reject null course")
    public void testAssignNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
    }

    @Test
    @DisplayName("Should remove a course by ID")
    public void testRemoveCourse() {
        teacher.assignCourse(java);

        assertTrue(teacher.removeCourse("CS101"));
        assertTrue(teacher.getCoursesTaught().isEmpty());
        assertFalse(teacher.removeCourse("CS101"));
        assertFalse(teacher.removeCourse(null));
    }

    @Test
    @DisplayName("Should not allow modifying courses from outside")
    public void testCoursesTaughtIsReadOnly() {
        teacher.assignCourse(java);
        List<Course> courses = teacher.getCoursesTaught();

        assertThrows(UnsupportedOperationException.class, () -> courses.clear());
    }

    @Test
    @DisplayName("Should include role and department in toString")
    public void testToString() {
        String result = teacher.toString();

        assertTrue(result.contains("Teacher"));
        assertTrue(result.contains("TCH001"));
        assertTrue(result.contains("Computer Science"));
    }
}