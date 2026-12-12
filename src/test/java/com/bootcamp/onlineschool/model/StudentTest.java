package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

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
        student = new Student("STU001", "John Doe", "john@school.edu", 21);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
        assertEquals(21, student.getAge());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email", 20);
        assertFalse(invalidStudent.isValidEmail());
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
        assertTrue(result.contains("age=21"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 25);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 21);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should accept valid age value")
    public void testValidAges() {
        student.setAge(16);
        assertEquals(16, student.getAge());
        student.setAge(50);
        assertEquals(50, student.getAge());
        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw exception for invalid age values")
    public void testInvalidAges() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }

    @Test
    @DisplayName("Should update age through setter")
    public void testAgeUpdate() {
        student.setAge(20);
        assertEquals(20, student.getAge());

        student.setAge(25);
        assertEquals(25, student.getAge());
    }

    @Test
    @DisplayName("Should accept valid school emails")
    public void testValidSchoolEmails() {
        assertTrue(new Student("STU010", "A", "student@school.edu", 20).isValidEmail());
        assertTrue(new Student("STU011", "B", "john.doe@school.edu", 20).isValidEmail());
    }

    @Test
    @DisplayName("Should reject emails outside the school domain")
    public void testInvalidSchoolEmails() {
        assertFalse(new Student("STU012", "C", "student@gmail.com", 20).isValidEmail());
        assertFalse(new Student("STU013", "D", "student@school.com", 20).isValidEmail());
        assertFalse(new Student("STU014", "E", "invalid", 20).isValidEmail());
    }

    @Test
    @DisplayName("Should reject edge-case emails")
    public void testEmailEdgeCases() {
        assertFalse(new Student("STU015", "F", "@school.edu", 20).isValidEmail());
        assertFalse(new Student("STU016", "G", "student@school.edu.fake", 20).isValidEmail());
        assertFalse(new Student("STU017", "H", "", 20).isValidEmail());
    }

    @Test
    @DisplayName("Should enroll student in a course")
    public void testEnrollInCourse() {
        Course java = new Course("CS101", "Intro to Java", 3);

        assertTrue(student.enrollInCourse(java));
        assertEquals(1, student.getEnrolledCourses().size());
        assertTrue(student.getEnrolledCourses().contains(java));
    }

    @Test
    @DisplayName("Should prevent duplicate enrollment")
    public void testDuplicateEnrollment() {
        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));

        assertFalse(student.enrollInCourse(new Course("CS101", "Intro to Java", 3)));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should reject null course")
    public void testEnrollNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
    }

    @Test
    @DisplayName("Should drop an enrolled course")
    public void testDropCourse() {
        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));
        student.enrollInCourse(new Course("MA201", "Calculus", 4));

        assertTrue(student.dropCourse("CS101"));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals("MA201", student.getEnrolledCourses().get(0).getCourseId());
    }

    @Test
    @DisplayName("Should return false when dropping a course not enrolled in")
    public void testDropNonExistentCourse() {
        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));

        assertFalse(student.dropCourse("NOPE"));
        assertFalse(student.dropCourse(null));
        assertEquals(1, student.getEnrolledCourses().size());
    }

    @Test
    @DisplayName("Should calculate total credits")
    public void testTotalCredits() {
        assertEquals(0, student.getTotalCredits());

        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));
        student.enrollInCourse(new Course("MA201", "Calculus", 4));
        assertEquals(7, student.getTotalCredits());

        student.dropCourse("MA201");
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should not allow modifying enrolled courses from outside")
    public void testEnrolledCoursesIsReadOnly() {
        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));
        List<Course> courses = student.getEnrolledCourses();

        assertThrows(UnsupportedOperationException.class,
                () -> courses.add(new Course("MA201", "Calculus", 4)));
    }

    @Test
    @DisplayName("Should calculate perfect GPA for all A's")
    public void testPerfectGpa() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("CS101", "Intro to Java", 3), "A");
        grades.put(new Course("MA201", "Calculus", 4), "A");

        assertEquals(4.0, student.calculateGpa(grades), 0.001);
        assertEquals(4.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should calculate GPA for mixed grades")
    public void testMixedGrades() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("CS101", "Intro to Java", 3), "A"); // 12 points
        grades.put(new Course("MA201", "Calculus", 4), "B");      // 12 points
        grades.put(new Course("PH101", "Physics", 2), "F");       // 0 points

        // 24 points / 9 credits
        assertEquals(24.0 / 9.0, student.calculateGpa(grades), 0.001);
    }

    @Test
    @DisplayName("Should weight GPA by credits")
    public void testCreditsWeighting() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("AR100", "Art Seminar", 1), "A");   // 4 points
        grades.put(new Course("CS300", "Algorithms", 4), "F");    // 0 points

        // weighted: 4 / 5 = 0.8 (an unweighted average would give 2.0)
        assertEquals(0.8, student.calculateGpa(grades), 0.001);
    }

    @Test
    @DisplayName("Should skip invalid grades")
    public void testInvalidGradesSkipped() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("CS101", "Intro to Java", 3), "A");
        grades.put(new Course("MA201", "Calculus", 4), "X");      // invalid letter
        grades.put(new Course("PH101", "Physics", 2), null);      // null grade
        grades.put(new Course("EN101", "English", 3), "");        // empty grade

        // only the A counts
        assertEquals(4.0, student.calculateGpa(grades), 0.001);
    }

    @Test
    @DisplayName("Should accept lowercase grades and ignore whitespace")
    public void testGradeNormalization() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("CS101", "Intro to Java", 2), "a");
        grades.put(new Course("MA201", "Calculus", 2), " b ");

        assertEquals(3.5, student.calculateGpa(grades), 0.001);
    }

    @Test
    @DisplayName("Should return 0.0 for empty or all-invalid grades")
    public void testEmptyAndAllInvalid() {
        assertEquals(0.0, student.calculateGpa(new HashMap<>()), 0.001);

        Map<Course, String> bad = new HashMap<>();
        bad.put(new Course("CS101", "Intro to Java", 3), "Z");
        assertEquals(0.0, student.calculateGpa(bad), 0.001);
        assertEquals(0.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should reject null grade map")
    public void testNullGradeMap() {
        assertThrows(IllegalArgumentException.class, () -> student.calculateGpa(null));
    }

    @Test
    @DisplayName("Should overwrite the previous GPA")
    public void testGpaIsUpdated() {
        student.setGpa(3.0);

        Map<Course, String> grades = new HashMap<>();
        grades.put(new Course("CS101", "Intro to Java", 3), "C");

        student.calculateGpa(grades);
        assertEquals(2.0, student.getGpa(), 0.001);
    }
}
