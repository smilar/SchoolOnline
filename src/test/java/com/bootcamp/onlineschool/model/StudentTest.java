package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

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
}
