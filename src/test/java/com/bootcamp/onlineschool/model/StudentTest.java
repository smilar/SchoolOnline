package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;
/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu",20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        // Valid emails
        Student validStudent1 = new Student(
                "STU002", "Student One", "student@school.edu", 20
        );

        Student validStudent2 = new Student(
                "STU003", "Student Two", "john.doe@school.edu", 20
        );

        assertTrue(student.isValidEmail());
        assertTrue(validStudent1.isValidEmail());
        assertTrue(validStudent2.isValidEmail());

        // Invalid emails
        Student invalidGmail = new Student(
                "STU004", "Student Three", "student@gmail.com", 20
        );

        Student invalidDomain = new Student(
                "STU005", "Student Four", "student@school.com", 20
        );

        Student invalidFormat = new Student(
                "STU006", "Student Five", "invalid", 20
        );

        assertFalse(invalidGmail.isValidEmail());
        assertFalse(invalidDomain.isValidEmail());
        assertFalse(invalidFormat.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 20);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 20);

        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());

    }


        @Test
        @DisplayName("Should accept valid ages")
        public void testValidAge() {
            assertEquals(20, student.getAge());

            student.setAge(16);
            assertEquals(16, student.getAge());

            student.setAge(50);
            assertEquals(50, student.getAge());

            student.setAge(100);
            assertEquals(100, student.getAge());
        }

        @Test
        @DisplayName("Should reject invalid ages")
        public void testInvalidAge() {
            assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
            assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
            assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
        }

        @Test
        @DisplayName("Should update age through setter")
        public void testAgeSetter() {
            student.setAge(30);
            assertEquals(30, student.getAge());
        }



    @Test
    @DisplayName("Should enroll student in a course")
    public void testEnrollInCourse() {
        Course course = new Course("CS101", "Java", 3);

        student.enrollInCourse(course);

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(course, student.getEnrolledCourses().get(0));
    }

    @Test
    @DisplayName("Should drop an enrolled course")
    public void testDropCourse() {
        Course course1 = new Course("CS101", "Java", 3);
        Course course2 = new Course("CS102", "Database", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        student.dropCourse("CS101");

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals("CS102",
                student.getEnrolledCourses().get(0).getCourseId());
    }

    @Test
    @DisplayName("Should calculate total credits correctly")
    public void testGetTotalCredits() {
        student.enrollInCourse(new Course("CS101", "Java", 3));
        student.enrollInCourse(new Course("CS102", "Database", 4));
        student.enrollInCourse(new Course("CS103", "Math", 2));

        assertEquals(9, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should prevent duplicate course enrollment")
    public void testDuplicateEnrollment() {
        Course course1 = new Course("CS101", "Java", 3);
        Course course2 = new Course("CS101", "Advanced Java", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should handle dropping a non-existent course")
    public void testDropNonExistentCourse() {
        student.enrollInCourse(new Course("CS101", "Java", 3));

        student.dropCourse("CS999");

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should calculate perfect GPA")
    public void testPerfectGpa() {
        Map<Course, String> grades = Map.of(
                new Course("CS101", "Java", 3), "A",
                new Course("CS102", "Database", 4), "A"
        );

        student.calculateGpa(grades);

        assertEquals(4.0, student.getGpa(), 0.0001);
    }

    @Test
    @DisplayName("Should calculate GPA with mixed grades")
    public void testMixedGradesCalculation() {
        Map<Course, String> grades = Map.of(
                new Course("CS101", "Java", 3), "A",
                new Course("CS102", "Database", 4), "B",
                new Course("CS103", "Math", 2), "C"
        );

        student.calculateGpa(grades);

        assertEquals(28.0 / 9.0, student.getGpa(), 0.0001);
    }

    @Test
    @DisplayName("Should reject invalid grades")
    public void testInvalidGradeHandling() {
        student.setGpa(2.5);

        Map<Course, String> grades = Map.of(
                new Course("CS101", "Java", 3), "X"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> student.calculateGpa(grades)
        );

        assertEquals(2.5, student.getGpa());
    }

    @Test
    @DisplayName("Should handle empty grade map")
    public void testEmptyGradeMap() {
        student.setGpa(3.5);

        student.calculateGpa(Map.of());

        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should calculate weighted GPA with different credits")
    public void testDifferentCourseCredits() {
        Map<Course, String> grades = Map.of(
                new Course("CS101", "Java", 3), "A",
                new Course("CS102", "Database", 1), "F"
        );

        student.calculateGpa(grades);

        assertEquals(3.0, student.getGpa(), 0.0001);
    }

    }
